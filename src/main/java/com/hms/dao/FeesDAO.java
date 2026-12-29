
package com.hms.dao;

import com.hms.model.Fee;
import com.hms.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FeesDAO {

    // Get living student details
    public Fee getLivingStudent(String mobileNo) {

        String sql = "SELECT mobileNo, name, email, roomNo " +
                "FROM student WHERE mobileNo = ? AND status = 'living'";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, mobileNo);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    Fee fee = new Fee();

                    fee.setMobileNo(rs.getString("mobileNo"));
                    fee.setStudentName(rs.getString("name"));
                    fee.setEmail(rs.getString("email"));
                    fee.setRoomNo(rs.getString("roomNo"));

                    return fee;
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    // Get fee history in correct chronological order
    public List<Fee> getFeesByMobile(String mobileNo) {

        List<Fee> fees = new ArrayList<>();

        String sql = "SELECT mobileNo, month, amount FROM fees " +
                "WHERE mobileNo = ? " +
                "ORDER BY STR_TO_DATE(month, '%b-%Y') DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, mobileNo);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    fees.add(new Fee(
                            rs.getString("mobileNo"),
                            rs.getString("month"),
                            rs.getString("amount")
                    ));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return fees;
    }

    // Check whether fee is already paid
    public boolean isFeePaid(String mobileNo, String month) {

        String sql = "SELECT 1 FROM fees " +
                "WHERE mobileNo = ? AND month = ? LIMIT 1";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, mobileNo);
            ps.setString(2, month);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Add monthly fee payment
    public boolean addFee(Fee fee) {

        String sql = "INSERT INTO fees (mobileNo, month, amount) " +
                "VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection()) {

            // Check duplicate using the same connection
            String checkSql = "SELECT 1 FROM fees " +
                    "WHERE mobileNo = ? AND month = ? LIMIT 1";

            try (PreparedStatement checkPs = con.prepareStatement(checkSql)) {

                checkPs.setString(1, fee.getMobileNo());
                checkPs.setString(2, fee.getMonth());

                try (ResultSet rs = checkPs.executeQuery()) {
                    if (rs.next()) {
                        return false;
                    }
                }
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, fee.getMobileNo());
                ps.setString(2, fee.getMonth());
                ps.setString(3, fee.getAmount());

                return ps.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
