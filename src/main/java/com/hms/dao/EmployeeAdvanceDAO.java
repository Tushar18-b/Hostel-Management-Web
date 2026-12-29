package com.hms.dao;

import com.hms.model.EmployeeAdvance;
import com.hms.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeeAdvanceDAO {

    public boolean isWorkingEmployee(String mobileNo) {
        String sql = "SELECT COUNT(*) FROM employee " +
                     "WHERE mobileNo = ? AND status = 'Working'";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, mobileNo);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() && rs.getInt(1) > 0;
            }

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean addAdvance(EmployeeAdvance advance) {
        String sql = "INSERT INTO employee_advances " +
                "(employeeMobileNo, amount, recoveredAmount, advanceDate, note, monthlyRecoveryAmount) " +
                "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, advance.getEmployeeMobileNo());
            ps.setBigDecimal(2, advance.getAmount());
            ps.setBigDecimal(3, advance.getRecoveredAmount());
            ps.setDate(4, advance.getAdvanceDate());
            ps.setString(5, advance.getNote());
            ps.setBigDecimal(6, advance.getMonthlyRecoveryAmount());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<EmployeeAdvance> getAllAdvances() {
        List<EmployeeAdvance> advances = new ArrayList<>();

        String sql = "SELECT * FROM employee_advances ORDER BY advanceDate DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                EmployeeAdvance advance = new EmployeeAdvance();

                advance.setId(rs.getLong("id"));
                advance.setEmployeeMobileNo(rs.getString("employeeMobileNo"));
                advance.setAmount(rs.getBigDecimal("amount"));
                advance.setRecoveredAmount(rs.getBigDecimal("recoveredAmount"));
                advance.setMonthlyRecoveryAmount(rs.getBigDecimal("monthlyRecoveryAmount"));
                advance.setAdvanceDate(rs.getDate("advanceDate"));
                advance.setNote(rs.getString("note"));

                advances.add(advance);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return advances;
    }
}