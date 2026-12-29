package com.hms.controller;

import com.hms.dao.EmployeeAdvanceDAO;
import com.hms.model.EmployeeAdvance;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Date;

@WebServlet("/employee-advances")
public class EmployeeAdvanceServlet extends HttpServlet {

    private EmployeeAdvanceDAO advanceDAO;

    @Override
    public void init() {
        advanceDAO = new EmployeeAdvanceDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        request.setAttribute("advances", advanceDAO.getAllAdvances());

        request.setAttribute("employees",
                new com.hms.dao.EmployeeDAO().getAllEmployees());

        request.getRequestDispatcher(
                "/WEB-INF/views/employee-advances.jsp"
        ).forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        try {
            String mobileNo = request.getParameter("employeeMobileNo");

            BigDecimal amount =
                    new BigDecimal(request.getParameter("amount"));

            BigDecimal monthlyRecovery =
                    new BigDecimal(request.getParameter("monthlyRecoveryAmount"));

            Date advanceDate =
                    Date.valueOf(request.getParameter("advanceDate"));

            String note = request.getParameter("note");

            if (mobileNo == null || mobileNo.trim().isEmpty()
                    || amount.compareTo(BigDecimal.ZERO) <= 0
                    || monthlyRecovery.compareTo(BigDecimal.ZERO) <= 0
                    || monthlyRecovery.compareTo(amount) > 0
                    || amount.scale() > 2
                    || monthlyRecovery.scale() > 2
                    || amount.precision() > 10
                    || monthlyRecovery.precision() > 10) {

                response.sendError(400, "Invalid advance details.");
                return;
            }

            if (!advanceDAO.isWorkingEmployee(mobileNo)) {
                response.sendError(400, "Invalid working employee.");
                return;
            }

            EmployeeAdvance advance = new EmployeeAdvance();

            advance.setEmployeeMobileNo(mobileNo);
            advance.setAmount(amount);
            advance.setRecoveredAmount(BigDecimal.ZERO);
            advance.setMonthlyRecoveryAmount(monthlyRecovery);
            advance.setAdvanceDate(advanceDate);
            advance.setNote(note == null || note.trim().isEmpty()
                    ? null : note.trim());

            if (advanceDAO.addAdvance(advance)) {
                response.sendRedirect(
                        request.getContextPath()
                        + "/employee-advances?success=true");
            } else {
                response.sendError(500, "Unable to save advance.");
            }

        } catch (IllegalArgumentException e) {
            response.sendError(400, "Please enter valid advance details.");
        }
    }
}