package com.hms.dao;

import com.hms.model.Payment;
import com.hms.util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PaymentDAO {

    public Payment getWorkingEmployee(String mobileNo) {
        String sql = "SELECT mobileNo, name, email, designation FROM employee WHERE mobileNo = ? AND status = 'Working'";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, mobileNo);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Payment payment = new Payment();
                    payment.setMobileNo(rs.getString("mobileNo"));
                    payment.setEmployeeName(rs.getString("name"));
                    payment.setEmail(rs.getString("email"));
                    payment.setDesignation(rs.getString("designation"));
                    return payment;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<Payment> getPaymentHistory(String mobileNo) {
        List<Payment> payments = new ArrayList<>();
        String sql = "SELECT mobileNo, month, amount FROM payment WHERE mobileNo = ? ORDER BY month DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, mobileNo);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    payments.add(new Payment(
                            rs.getString("mobileNo"),
                            rs.getString("month"),
                            rs.getString("amount")
                    ));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return payments;
    }

    public boolean isPaymentDone(String mobileNo, String month) {
        String sql = "SELECT COUNT(*) FROM payment WHERE mobileNo = ? AND month = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, mobileNo);
            ps.setString(2, month);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() && rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean addPayment(Payment payment) {
        String sql = "INSERT INTO payment (mobileNo, month, amount) VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, payment.getMobileNo());
            ps.setString(2, payment.getMonth());
            ps.setString(3, payment.getAmount());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
