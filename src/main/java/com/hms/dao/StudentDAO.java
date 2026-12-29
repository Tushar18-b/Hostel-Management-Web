package com.hms.dao;

import com.hms.model.Student;
import com.hms.util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {

    public boolean addStudent(Student s) {
        String sql = "INSERT INTO student (mobileNo,name,father,mother,email,address,college,aadhaar,roomNo,status) VALUES (?,?,?,?,?,?,?,?,?,'living')";
        try (Connection con = DBConnection.getConnection()) {
            con.setAutoCommit(false);
            try (PreparedStatement lock = con.prepareStatement("SELECT number FROM room WHERE number=? AND activate='Yes' FOR UPDATE")) {
                lock.setString(1, s.getRoomNo());
                try (ResultSet rs = lock.executeQuery()) { if (!rs.next()) { con.rollback(); return false; } }
            }
            int occupied;
            try (PreparedStatement count = con.prepareStatement("SELECT COUNT(*) FROM student WHERE roomNo=? AND status='living'")) {
                count.setString(1, s.getRoomNo()); try (ResultSet rs=count.executeQuery()) { rs.next(); occupied=rs.getInt(1); }
            }
            if (occupied >= 3) { con.rollback(); return false; }
            try (PreparedStatement ps=con.prepareStatement(sql)) {
                ps.setString(1,s.getMobileNo()); ps.setString(2,s.getName()); ps.setString(3,s.getFather());
                ps.setString(4,s.getMother()); ps.setString(5,s.getEmail()); ps.setString(6,s.getAddress());
                ps.setString(7,s.getCollege()); ps.setString(8,s.getAadhaar()); ps.setString(9,s.getRoomNo()); ps.executeUpdate();
            }
            syncRoomStatus(con, s.getRoomNo()); con.commit(); return true;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }

    public List<Student> getAllStudents() {
        List<Student> list = new ArrayList<>();
        String sql = "SELECT * FROM student ORDER BY name";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(mapStudent(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<Student> getLivingStudents() {
        return getStudentsByStatus("living");
    }

    public List<Student> getLeftStudents() {
        return getStudentsByStatus("leaved");
    }

    private List<Student> getStudentsByStatus(String status) {
        List<Student> list = new ArrayList<>();
        String sql = "SELECT * FROM student WHERE status=? ORDER BY name";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, status);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapStudent(rs));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public Student getStudentByMobile(String mobileNo) {
        String sql = "SELECT * FROM student WHERE mobileNo=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, mobileNo);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapStudent(rs);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean updateStudent(Student s) {
        String sql = "UPDATE student SET name=?,father=?,mother=?,email=?,address=?,college=?,aadhaar=? WHERE mobileNo=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, s.getName());
            ps.setString(2, s.getFather());
            ps.setString(3, s.getMother());
            ps.setString(4, s.getEmail());
            ps.setString(5, s.getAddress());
            ps.setString(6, s.getCollege());
            ps.setString(7, s.getAadhaar());
            ps.setString(8, s.getMobileNo());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean markStudentLeft(String mobileNo) {
        try (Connection con=DBConnection.getConnection()) {
            con.setAutoCommit(false); String roomNo=null;
            try (PreparedStatement find=con.prepareStatement("SELECT roomNo FROM student WHERE mobileNo=? AND status='living' FOR UPDATE")) {
                find.setString(1,mobileNo); try(ResultSet rs=find.executeQuery()){ if(rs.next()) roomNo=rs.getString(1); else {con.rollback(); return false;} }
            }
            try(PreparedStatement ps=con.prepareStatement("UPDATE student SET status='leaved' WHERE mobileNo=? AND status='living'")){
                ps.setString(1,mobileNo); if(ps.executeUpdate()==0){con.rollback();return false;}
            }
            syncRoomStatus(con, roomNo); con.commit(); return true;
        } catch(SQLException e){e.printStackTrace();return false;}
    }

    private void syncRoomStatus(Connection con, String roomNo) throws SQLException {
        try (PreparedStatement ps=con.prepareStatement("UPDATE room SET roomStatus=CASE WHEN (SELECT COUNT(*) FROM student WHERE roomNo=? AND status='living') >= 3 THEN 'Booked' ELSE 'Not Booked' END WHERE number=?")) {
            ps.setString(1,roomNo); ps.setString(2,roomNo); ps.executeUpdate();
        }
    }

    public int getTotalStudents() {
        return count("SELECT COUNT(*) FROM student");
    }

    public int getLivingCount() {
        return count("SELECT COUNT(*) FROM student WHERE status='living'");
    }

    private int count(String sql) {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    private Student mapStudent(ResultSet rs) throws SQLException {
        return new Student(
                rs.getString("mobileNo"),
                rs.getString("name"),
                rs.getString("father"),
                rs.getString("mother"),
                rs.getString("email"),
                rs.getString("address"),
                rs.getString("college"),
                rs.getString("aadhaar"),
                rs.getString("roomNo"),
                rs.getString("status")
        );
    }
    public boolean permanentlyDeleteLeftStudent(String mobileNo) {

        String deleteAttendance =
                "DELETE FROM attendance WHERE mobileNo=?";

        String deleteStudent =
                "DELETE FROM student WHERE mobileNo=? AND status='leaved'";

        try (Connection con = DBConnection.getConnection()) {

            con.setAutoCommit(false);

            try {
                // Delete student's attendance history
                try (PreparedStatement ps =
                             con.prepareStatement(deleteAttendance)) {

                    ps.setString(1, mobileNo);
                    ps.executeUpdate();
                }

                // Delete only if student has left
                int deleted;

                try (PreparedStatement ps =
                             con.prepareStatement(deleteStudent)) {

                    ps.setString(1, mobileNo);
                    deleted = ps.executeUpdate();
                }

                if (deleted != 1) {
                    con.rollback();
                    return false;
                }

                con.commit();
                return true;

            } catch (SQLException e) {
                con.rollback();
                throw e;
            }

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
