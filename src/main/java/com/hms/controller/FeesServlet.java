package com.hms.controller;

import com.hms.dao.AnnualFeesDAO;
import com.hms.model.Fee;
import com.hms.model.AnnualFeePayment;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDate;

@WebServlet("/fees")
public class FeesServlet extends HttpServlet {

    private final AnnualFeesDAO dao = new AnnualFeesDAO();

    private String getAcademicYear() {
        LocalDate today = LocalDate.now();
        int year = today.getYear();

        if (today.getMonthValue() < 4) {
            year--;
        }

        return year + "-" + (year + 1);
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        String mobileNo = request.getParameter("mobileNo");
        String receiptNo = request.getParameter("receiptNo");

        request.setAttribute("annualFee", AnnualFeesDAO.ANNUAL_FEE);
        request.setAttribute("academicYear", getAcademicYear());

        if (mobileNo != null && !mobileNo.trim().isEmpty()) {

            mobileNo = mobileNo.trim();
            Fee student = dao.getLivingStudent(mobileNo);

            if (student == null) {
                request.setAttribute("error",
                        "Living student not found. Check the mobile number.");
            } else {
                loadStudentData(request, student);

                if (receiptNo != null && !receiptNo.trim().isEmpty()) {
                    AnnualFeePayment receipt =
                            dao.getPaymentByReceipt(receiptNo.trim());

                    if (receipt != null &&
                            receipt.getMobileNo().equals(mobileNo)) {
                        request.setAttribute("receipt", receipt);
                    }
                }
            }
        }

        request.getRequestDispatcher("/WEB-INF/views/fees.jsp")
                .forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String mobileNo = request.getParameter("mobileNo");
        String amountText = request.getParameter("amount");

        if (mobileNo != null) mobileNo = mobileNo.trim();
        if (amountText != null) amountText = amountText.trim();

        String error = null;
        BigDecimal amount = null;
        String academicYear = getAcademicYear();

        if (mobileNo == null || !mobileNo.matches("\\d{10}")) {
            error = "Enter a valid 10-digit mobile number.";
        } else if (amountText == null || amountText.isEmpty()) {
            error = "Please enter the installment amount.";
        } else {
            try {
                amount = new BigDecimal(amountText);

                if (amount.compareTo(BigDecimal.ZERO) <= 0) {
                    error = "Amount must be greater than zero.";
                } else if (amount.scale() > 2) {
                    error = "Maximum two decimal places are allowed.";
                }
            } catch (NumberFormatException e) {
                error = "Enter a valid payment amount.";
            }
        }

        if (error == null) {
            Fee student = dao.getLivingStudent(mobileNo);

            if (student == null) {
                error = "Living student not found.";
            } else {
                BigDecimal paid =
                        dao.getTotalPaid(mobileNo, academicYear);

                BigDecimal pending =
                        AnnualFeesDAO.ANNUAL_FEE.subtract(paid);

                if (amount.compareTo(pending) > 0) {
                    error = "Payment exceeds pending balance of Rs. "
                            + pending.toPlainString();
                } else if (dao.addPayment(mobileNo, academicYear, amount)) {

                    // Retrieve the latest payment receipt after successful save.
                    java.util.List<com.hms.model.AnnualFeePayment> payments =
                            dao.getPayments(mobileNo, academicYear);

                    if (!payments.isEmpty()) {
                        String savedReceipt =
                                payments.get(0).getReceiptNo();

                        response.sendRedirect(request.getContextPath()
                                + "/fees?mobileNo=" + mobileNo
                                + "&receiptNo=" + savedReceipt
                                + "&success=1");
                        return;
                    }

                    error = "Payment saved, but receipt could not be loaded.";
                } else {
                    error = "Unable to save payment. Please check the pending balance and try again.";
                }
            }
        }

        request.setAttribute("error", error);
        request.setAttribute("annualFee", AnnualFeesDAO.ANNUAL_FEE);
        request.setAttribute("academicYear", academicYear);

        if (mobileNo != null && mobileNo.matches("\\d{10}")) {
            Fee student = dao.getLivingStudent(mobileNo);

            if (student != null) {
                loadStudentData(request, student);
                request.setAttribute("enteredAmount", amountText);
            }
        }

        request.getRequestDispatcher("/WEB-INF/views/fees.jsp")
                .forward(request, response);
    }

    private void loadStudentData(HttpServletRequest request, Fee student) {

        String mobileNo = student.getMobileNo();
        String year = getAcademicYear();

        BigDecimal totalPaid = dao.getTotalPaid(mobileNo, year);
        BigDecimal pending = AnnualFeesDAO.ANNUAL_FEE.subtract(totalPaid);

        request.setAttribute("student", student);
        request.setAttribute("totalPaid", totalPaid);
        request.setAttribute("pending", pending);
        request.setAttribute("payments", dao.getPayments(mobileNo, year));
    }
}