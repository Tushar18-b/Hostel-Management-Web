package com.hms.controller;

import com.hms.dao.EmployeeAttendanceDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.time.LocalDate;

@WebServlet("/employee-attendance")
public class EmployeeAttendanceServlet extends HttpServlet {

    private final EmployeeAttendanceDAO dao = new EmployeeAttendanceDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String date = request.getParameter("date");
        if (date == null || !date.matches("\\d{4}-\\d{2}-\\d{2}")) {
            date = LocalDate.now().toString();
        }

        request.setAttribute("selectedDate", date);
        request.setAttribute("employees", dao.getAttendance(date));

        request.getRequestDispatcher(
                "/WEB-INF/views/employee-attendance.jsp"
        ).forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String date = request.getParameter("date");
        if (date == null || !date.matches("\\d{4}-\\d{2}-\\d{2}")) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid date");
            return;
        }

        for (String mobileNo : request.getParameterMap().keySet()) {
            if (mobileNo.startsWith("status_")) {
                String employeeMobile = mobileNo.substring(7);
                String status = request.getParameter(mobileNo);
                dao.saveAttendance(employeeMobile, date, status);
            }
        }

        response.sendRedirect(request.getContextPath()
                + "/employee-attendance?date=" + date + "&success=1");
    }
}