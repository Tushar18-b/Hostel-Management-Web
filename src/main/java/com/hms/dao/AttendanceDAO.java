package com.hms.dao;

import com.hms.util.DBConnection;
import java.sql.*;
import java.util.*;

public class AttendanceDAO {
    public List<Map<String,String>> getDaily(String date) {
        List<Map<String,String>> rows = new ArrayList<>();
        String sql = "SELECT s.mobileNo,s.name,s.roomNo,a.attendanceStatus FROM student s LEFT JOIN attendance a ON a.mobileNo=s.mobileNo AND a.attendanceDate=? WHERE s.status='living' ORDER BY s.roomNo,s.name";
        try(Connection c=DBConnection.getConnection(); PreparedStatement p=c.prepareStatement(sql)) {
            p.setDate(1,java.sql.Date.valueOf(date)); try(ResultSet rs=p.executeQuery()) { while(rs.next()) {
                Map<String,String> m=new HashMap<>(); m.put("mobileNo",rs.getString("mobileNo"));m.put("name",rs.getString("name"));m.put("roomNo",rs.getString("roomNo"));m.put("attendanceStatus",rs.getString("attendanceStatus"));rows.add(m);
            }}
        } catch(SQLException e){e.printStackTrace();} return rows;
    }
    public boolean save(String date, String[] mobiles, String[] statuses) {
        String sql="INSERT INTO attendance(mobileNo,attendanceDate,attendanceStatus) VALUES(?,?,?) ON DUPLICATE KEY UPDATE attendanceStatus=VALUES(attendanceStatus),markedAt=CURRENT_TIMESTAMP";
        try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement(sql)) {
            c.setAutoCommit(false);
            for(int i=0;i<mobiles.length;i++){if(!"Present".equals(statuses[i]) && !"Absent".equals(statuses[i]))continue;p.setString(1,mobiles[i]);p.setDate(2,java.sql.Date.valueOf(date));p.setString(3,statuses[i]);p.addBatch();}
            p.executeBatch();c.commit();return true;
        }catch(SQLException|IllegalArgumentException e){e.printStackTrace();return false;}
    }
    public List<Map<String,String>> history(String date){
        List<Map<String,String>> rows=new ArrayList<>();String sql="SELECT s.mobileNo,s.name,s.roomNo,a.attendanceStatus FROM attendance a JOIN student s ON s.mobileNo=a.mobileNo WHERE a.attendanceDate=? ORDER BY s.roomNo,s.name";
        try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement(sql)){p.setDate(1,java.sql.Date.valueOf(date));try(ResultSet rs=p.executeQuery()){while(rs.next()){Map<String,String>m=new HashMap<>();m.put("mobileNo",rs.getString(1));m.put("name",rs.getString(2));m.put("roomNo",rs.getString(3));m.put("attendanceStatus",rs.getString(4));rows.add(m);}}}catch(SQLException e){e.printStackTrace();}return rows;
    }
    public List<Map<String,String>> percentages(){
        List<Map<String,String>> rows=new ArrayList<>();String sql="SELECT s.mobileNo,s.name,COUNT(a.id) total,SUM(a.attendanceStatus='Present') present FROM student s LEFT JOIN attendance a ON a.mobileNo=s.mobileNo GROUP BY s.mobileNo,s.name ORDER BY s.name";
        try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement(sql);ResultSet rs=p.executeQuery()){while(rs.next()){int total=rs.getInt("total"),present=rs.getInt("present");Map<String,String>m=new HashMap<>();m.put("mobileNo",rs.getString("mobileNo"));m.put("name",rs.getString("name"));m.put("total",String.valueOf(total));m.put("percentage",total==0?"0.0":String.format(Locale.US,"%.1f",present*100.0/total));rows.add(m);}}catch(SQLException e){e.printStackTrace();}return rows;
    }
}
