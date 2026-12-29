package com.hms.dao;

import com.hms.util.DBConnection;
import java.sql.*;
import java.util.*;

public class EmployeeAttendanceDAO {

    public List<Map<String, Object>> getAttendance(String date) {
        List<Map<String, Object>> list = new ArrayList<>();

        String sql = "SELECT e.mobileNo, e.name, e.designation, " +
                "a.attendanceStatus FROM employee e " +
                "LEFT JOIN employee_attendance a " +
                "ON e.mobileNo = a.employeeMobileNo AND a.attendanceDate = ? " +
                "WHERE e.status = 'Working' ORDER BY e.name";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDate(1, java.sql.Date.valueOf(date));

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Map<String, Object> row = new HashMap<>();
                    row.put("mobileNo", rs.getString("mobileNo"));
                    row.put("name", rs.getString("name"));
                    row.put("designation", rs.getString("designation"));
                    row.put("status", rs.getString("attendanceStatus") == null
                            ? "Not Marked" : rs.getString("attendanceStatus"));
                    list.add(row);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public boolean saveAttendance(String mobileNo, String date, String status) {
        if (!Arrays.asList("Present", "Absent", "Leave").contains(status)) {
            return false;
        }

        String sql = "INSERT INTO employee_attendance " +
                "(employeeMobileNo, attendanceDate, attendanceStatus) " +
                "SELECT mobileNo, ?, ? FROM employee " +
                "WHERE mobileNo = ? AND status = 'Working' " +
                "ON DUPLICATE KEY UPDATE " +
                "attendanceStatus = VALUES(attendanceStatus), " +
                "markedAt = CURRENT_TIMESTAMP";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDate(1, java.sql.Date.valueOf(date));
            ps.setString(2, status);
            ps.setString(3, mobileNo);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public Map<String, Integer> getMonthlySummary(String mobileNo, String month) {
        Map<String, Integer> summary = new HashMap<>();
        summary.put("Present", 0);
        summary.put("Absent", 0);
        summary.put("Leave", 0);

        String sql = "SELECT attendanceStatus, COUNT(*) total " +
                "FROM employee_attendance WHERE employeeMobileNo = ? " +
                "AND DATE_FORMAT(attendanceDate, '%Y-%m') = ? " +
                "GROUP BY attendanceStatus";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, mobileNo);
            ps.setString(2, month);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    summary.put(rs.getString("attendanceStatus"), rs.getInt("total"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return summary;
    }
}