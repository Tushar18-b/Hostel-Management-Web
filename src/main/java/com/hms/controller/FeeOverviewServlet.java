package com.hms.controller;

import com.hms.dao.FeeOverviewDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@WebServlet("/fee-overview")
public class FeeOverviewServlet extends HttpServlet {

    private final FeeOverviewDAO dao = new FeeOverviewDAO();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        LocalDate today = LocalDate.now();
        int year = today.getYear();

        if (today.getMonthValue() < 4) {
            year--;
        }

        String academicYear = year + "-" + (year + 1);

        List<Map<String, Object>> students =
                dao.getOverview(academicYear);

        BigDecimal totalFee = BigDecimal.ZERO;
        BigDecimal totalPaid = BigDecimal.ZERO;
        BigDecimal totalPending = BigDecimal.ZERO;

        for (Map<String, Object> student : students) {
            totalFee = totalFee.add(new BigDecimal("50000.00"));
            totalPaid = totalPaid.add((BigDecimal) student.get("totalPaid"));
            totalPending = totalPending.add((BigDecimal) student.get("pending"));
        }

        request.setAttribute("students", students);
        request.setAttribute("academicYear", academicYear);
        request.setAttribute("totalStudents", students.size());
        request.setAttribute("totalFee", totalFee);
        request.setAttribute("totalPaid", totalPaid);
        request.setAttribute("totalPending", totalPending);

        request.getRequestDispatcher(
                "/WEB-INF/views/fee-overview.jsp"
        ).forward(request, response);
    }
}