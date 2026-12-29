package com.hms.controller;

import com.hms.dao.StudentDAO;
import com.hms.dao.RoomDAO;
import com.hms.dao.EmployeeDAO;
import com.hms.util.DBConnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.math.BigDecimal;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.util.Locale;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

@WebServlet("/dashboard")
public class DashboardServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        StudentDAO studentDAO = new StudentDAO();
        RoomDAO roomDAO = new RoomDAO();
        EmployeeDAO employeeDAO = new EmployeeDAO();

        request.setAttribute("totalStudents",
                studentDAO.getTotalStudents());

        request.setAttribute("totalRooms",
                roomDAO.getTotalRooms());

        request.setAttribute("totalEmployees",
                employeeDAO.getTotalEmployees());

        // Calculate current academic year (April to March)
        LocalDate today = LocalDate.now();
        int year = today.getYear();

        if (today.getMonthValue() < 4) {
            year--;
        }

        String academicYear = year + "-" + (year + 1);

        BigDecimal totalCollected = BigDecimal.ZERO;
        BigDecimal totalPending = BigDecimal.ZERO;
        BigDecimal totalExpected = BigDecimal.ZERO;

        String sql =
            "SELECT COUNT(*) AS studentCount FROM student " +
            "WHERE status = 'living'";

        String paymentSql =
            "SELECT COALESCE(SUM(amount), 0) FROM annual_fee_payments " +
            "WHERE academicYear = ?";

        try (Connection con = DBConnection.getConnection()) {

            int livingStudents = 0;

            try (PreparedStatement ps = con.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    livingStudents = rs.getInt("studentCount");
                }
            }

            totalExpected = new BigDecimal("50000.00")
                    .multiply(BigDecimal.valueOf(livingStudents));

            try (PreparedStatement ps =
                         con.prepareStatement(paymentSql)) {

                ps.setString(1, academicYear);

                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        totalCollected = rs.getBigDecimal(1);
                    }
                }
            }

            totalPending = totalExpected.subtract(totalCollected);

            if (totalPending.compareTo(BigDecimal.ZERO) < 0) {
                totalPending = BigDecimal.ZERO;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        BigDecimal percentage = BigDecimal.ZERO;

        if (totalExpected.compareTo(BigDecimal.ZERO) > 0) {
            percentage = totalCollected.multiply(new BigDecimal("100"))
                    .divide(totalExpected, 2,
                            java.math.RoundingMode.HALF_UP);
        }

        NumberFormat currency =
                NumberFormat.getCurrencyInstance(new Locale("en", "IN"));

        request.setAttribute("totalFeeCollected",
                currency.format(totalCollected));

        request.setAttribute("totalFeePending",
                currency.format(totalPending));

        request.setAttribute("feeCollectionPercentage",
                percentage);

        request.setAttribute("academicYear", academicYear);

        request.getRequestDispatcher(
                "/WEB-INF/views/dashboard.jsp"
        ).forward(request, response);
    }
}