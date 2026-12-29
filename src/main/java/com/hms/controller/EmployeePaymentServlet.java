package com.hms.controller;

import com.hms.dao.PaymentDAO;
import com.hms.model.Payment;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

@WebServlet("/payments")
public class EmployeePaymentServlet extends HttpServlet {

    private final PaymentDAO dao = new PaymentDAO();
    private static final DateTimeFormatter MONTH_FORMAT =
            DateTimeFormatter.ofPattern("MMM-yyyy", Locale.ENGLISH);

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String mobileNo = request.getParameter("mobileNo");

        if (mobileNo != null && !mobileNo.trim().isEmpty()) {
            mobileNo = mobileNo.trim();
            Payment employee = dao.getWorkingEmployee(mobileNo);

            if (employee == null) {
                request.setAttribute("error", "Working employee not found.");
            } else {
                String month = LocalDate.now().format(MONTH_FORMAT);
                employee.setMonth(month);
                employee.setAmount("10000");

                request.setAttribute("employee", employee);
                request.setAttribute("payments", dao.getPaymentHistory(mobileNo));
                request.setAttribute("alreadyPaid", dao.isPaymentDone(mobileNo, month));
            }
        }

        request.getRequestDispatcher("/WEB-INF/views/payments.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String mobileNo = request.getParameter("mobileNo");
        String month = request.getParameter("month");
        String amount = request.getParameter("amount");

        String error = null;

        if (mobileNo == null || !mobileNo.matches("\\d{10}")) {
            error = "Enter a valid 10-digit mobile number.";
        } else if (month == null || !month.matches("[A-Za-z]{3}-\\d{4}")) {
            error = "Invalid payment month.";
        } else if (amount == null || !amount.matches("\\d+(\\.\\d{1,2})?")) {
            error = "Enter a valid payment amount.";
        }

        if (error == null) {
            Payment employee = dao.getWorkingEmployee(mobileNo);

            if (employee == null) {
                error = "Working employee not found.";
            } else if (dao.isPaymentDone(mobileNo, month)) {
                error = "Payment has already been recorded for this month.";
            } else {
                boolean saved = dao.addPayment(new Payment(mobileNo, month, amount));

                if (saved) {
                    response.sendRedirect(request.getContextPath()
                            + "/payments?mobileNo=" + mobileNo + "&success=1");
                    return;
                }
                error = "Unable to save payment. Please try again.";
            }
        }

        request.setAttribute("error", error);

        if (mobileNo != null && mobileNo.matches("\\d{10}")) {
            Payment employee = dao.getWorkingEmployee(mobileNo);
            if (employee != null) {
                employee.setMonth(month);
                employee.setAmount(amount);
                request.setAttribute("employee", employee);
                request.setAttribute("payments", dao.getPaymentHistory(mobileNo));
                request.setAttribute("alreadyPaid", dao.isPaymentDone(mobileNo, month));
            }
        }

        request.getRequestDispatcher("/WEB-INF/views/payments.jsp").forward(request, response);
    }
}
