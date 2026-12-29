package com.hms.controller;

import com.hms.dao.SettingsDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.Map;

@WebServlet("/settings")
public class SettingsServlet extends HttpServlet {

    private SettingsDAO settingsDAO;

    @Override
    public void init() {
        settingsDAO = new SettingsDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        request.setAttribute("settings", settingsDAO.getAllSettings());

        request.getRequestDispatcher(
                "/WEB-INF/views/settings.jsp"
        ).forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        try {
            String hostelName = request.getParameter("hostelName");
            String address = request.getParameter("address");
            String contact = request.getParameter("contact");
            String email = request.getParameter("email");
            String annualFee = request.getParameter("annualFee");
            String academicYear = request.getParameter("academicYear");

            if (hostelName == null || hostelName.trim().isEmpty()
                    || annualFee == null || academicYear == null
                    || !academicYear.matches("\\d{4}-\\d{4}")) {

                response.sendError(400, "Please enter valid settings.");
                return;
            }

            BigDecimal fee = new BigDecimal(annualFee);

            if (fee.compareTo(BigDecimal.ZERO) <= 0
                    || fee.scale() > 2
                    || fee.precision() > 10) {

                response.sendError(400, "Invalid annual fee.");
                return;
            }

            Map<String, String> values = new LinkedHashMap<>();

            values.put("hostelName", hostelName.trim());
            values.put("address", address == null ? "" : address.trim());
            values.put("contact", contact == null ? "" : contact.trim());
            values.put("email", email == null ? "" : email.trim());
            values.put("annualFee", fee.toPlainString());
            values.put("academicYear", academicYear);

            if (settingsDAO.saveAllSettings(values)) {
                response.sendRedirect(
                        request.getContextPath() + "/settings?success=true");
            } else {
                response.sendError(500, "Unable to save settings.");
            }

        } catch (NumberFormatException e) {
            response.sendError(400, "Please enter a valid annual fee.");
        }
    }
}