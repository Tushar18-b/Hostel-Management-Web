package com.hms.dao;

import com.hms.model.Fee;
import com.hms.model.AnnualFeePayment;
import com.hms.util.DBConnection;

import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class AnnualFeesDAO {

    public static final BigDecimal ANNUAL_FEE =
            new BigDecimal("50000.00");

    public Fee getLivingStudent(String mobileNo) {
        String sql = "SELECT mobileNo, name, email, roomNo " +
                "FROM student WHERE mobileNo = ? AND status = 'living'";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, mobileNo);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Fee student = new Fee();
                    student.setMobileNo(rs.getString("mobileNo"));
                    student.setStudentName(rs.getString("name"));
                    student.setEmail(rs.getString("email"));
                    student.setRoomNo(rs.getString("roomNo"));
                    return student;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public BigDecimal getTotalPaid(String mobileNo, String year) {
        String sql = "SELECT COALESCE(SUM(amount), 0) " +
                "FROM annual_fee_payments WHERE mobileNo = ? AND academicYear = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, mobileNo);
            ps.setString(2, year);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getBigDecimal(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return BigDecimal.ZERO;
    }

    public List<AnnualFeePayment> getPayments(String mobileNo, String year) {
        List<AnnualFeePayment> payments = new ArrayList<>();

        String sql = "SELECT paymentId, mobileNo, academicYear, amount, " +
                "paymentDate, receiptNo FROM annual_fee_payments " +
                "WHERE mobileNo = ? AND academicYear = ? ORDER BY paymentDate DESC, paymentId DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, mobileNo);
            ps.setString(2, year);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    AnnualFeePayment p = new AnnualFeePayment();
                    p.setPaymentId(rs.getLong("paymentId"));
                    p.setMobileNo(rs.getString("mobileNo"));
                    p.setAcademicYear(rs.getString("academicYear"));
                    p.setAmount(rs.getBigDecimal("amount"));
                    p.setPaymentDate(rs.getTimestamp("paymentDate"));
                    p.setReceiptNo(rs.getString("receiptNo"));
                    payments.add(p);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return payments;
    }

    public AnnualFeePayment getPaymentByReceipt(String receiptNo) {
        String sql = "SELECT paymentId, mobileNo, academicYear, amount, " +
                "paymentDate, receiptNo FROM annual_fee_payments WHERE receiptNo = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, receiptNo);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    AnnualFeePayment p = new AnnualFeePayment();
                    p.setPaymentId(rs.getLong("paymentId"));
                    p.setMobileNo(rs.getString("mobileNo"));
                    p.setAcademicYear(rs.getString("academicYear"));
                    p.setAmount(rs.getBigDecimal("amount"));
                    p.setPaymentDate(rs.getTimestamp("paymentDate"));
                    p.setReceiptNo(rs.getString("receiptNo"));
                    return p;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean addPayment(String mobileNo, String year, BigDecimal amount) {
        String lockSql = "SELECT mobileNo FROM student " +
                "WHERE mobileNo = ? AND status = 'living' FOR UPDATE";

        String sumSql = "SELECT COALESCE(SUM(amount), 0) " +
                "FROM annual_fee_payments WHERE mobileNo = ? AND academicYear = ?";

        String insertSql = "INSERT INTO annual_fee_payments " +
                "(mobileNo, academicYear, amount, receiptNo) VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection()) {
            con.setAutoCommit(false);

            try {
                // Lock the student row to prevent simultaneous overpayments.
                try (PreparedStatement ps = con.prepareStatement(lockSql)) {
                    ps.setString(1, mobileNo);
                    try (ResultSet rs = ps.executeQuery()) {
                        if (!rs.next()) {
                            con.rollback();
                            return false;
                        }
                    }
                }

                BigDecimal paid = BigDecimal.ZERO;

                try (PreparedStatement ps = con.prepareStatement(sumSql)) {
                    ps.setString(1, mobileNo);
                    ps.setString(2, year);
                    try (ResultSet rs = ps.executeQuery()) {
                        if (rs.next()) paid = rs.getBigDecimal(1);
                    }
                }

                BigDecimal remaining = ANNUAL_FEE.subtract(paid);

                if (amount.compareTo(BigDecimal.ZERO) <= 0 ||
                        amount.compareTo(remaining) > 0) {
                    con.rollback();
                    return false;
                }

                String receipt = "HMS-" + year.replace("-", "") + "-" +
                        UUID.randomUUID().toString().substring(0, 8).toUpperCase();

                try (PreparedStatement ps = con.prepareStatement(insertSql)) {
                    ps.setString(1, mobileNo);
                    ps.setString(2, year);
                    ps.setBigDecimal(3, amount);
                    ps.setString(4, receipt);
                    ps.executeUpdate();
                }

                con.commit();
                return true;

            } catch (SQLException e) {
                con.rollback();
                throw e;
            } finally {
                con.setAutoCommit(true);
            }

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}