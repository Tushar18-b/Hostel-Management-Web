package com.hms.dao;

import com.hms.util.DBConnection;
import java.math.BigDecimal;
import java.sql.*;
import java.util.*;

public class FeeOverviewDAO {

    public List<Map<String, Object>> getOverview(String academicYear) {
        List<Map<String, Object>> students = new ArrayList<>();

        String sql =
            "SELECT s.mobileNo, s.name, s.roomNo, " +
            "COALESCE(p.totalPaid, 0) AS totalPaid " +
            "FROM student s " +
            "LEFT JOIN (" +
            " SELECT mobileNo, SUM(amount) AS totalPaid " +
            " FROM annual_fee_payments WHERE academicYear = ? " +
            " GROUP BY mobileNo" +
            ") p ON s.mobileNo = p.mobileNo " +
            "WHERE s.status = 'living' ORDER BY s.name";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, academicYear);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    BigDecimal paid = rs.getBigDecimal("totalPaid");
                    BigDecimal annualFee = new BigDecimal("50000.00");
                    BigDecimal pending = annualFee.subtract(paid);

                    String status;
                    if (pending.compareTo(BigDecimal.ZERO) <= 0) {
                        status = "Paid";
                    } else if (paid.compareTo(BigDecimal.ZERO) > 0) {
                        status = "Partial";
                    } else {
                        status = "Unpaid";
                    }

                    Map<String, Object> row = new HashMap<>();
                    row.put("mobileNo", rs.getString("mobileNo"));
                    row.put("name", rs.getString("name"));
                    row.put("roomNo", rs.getString("roomNo"));
                    row.put("totalPaid", paid);
                    row.put("pending", pending.max(BigDecimal.ZERO));
                    row.put("status", status);

                    students.add(row);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return students;
    }
}