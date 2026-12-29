package com.hms.controller;

import com.hms.util.DBConnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

@WebServlet("/change-password")
public class ChangePasswordServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("username") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        String username = (String) session.getAttribute("username");
        String currentPassword = request.getParameter("currentPassword");
        String newPassword = request.getParameter("newPassword");
        String confirmPassword = request.getParameter("confirmPassword");

        String redirect = request.getContextPath() + "/settings";

        if (currentPassword == null || newPassword == null
                || confirmPassword == null
                || currentPassword.isEmpty()
                || newPassword.isEmpty()
                || confirmPassword.isEmpty()) {

            response.sendRedirect(redirect + "?passwordError=empty");
            return;
        }

        if (newPassword.length() < 8 || newPassword.length() > 64) {
            response.sendRedirect(redirect + "?passwordError=length");
            return;
        }

        if (!newPassword.equals(confirmPassword)) {
            response.sendRedirect(redirect + "?passwordError=mismatch");
            return;
        }

        if (currentPassword.equals(newPassword)) {
            response.sendRedirect(redirect + "?passwordError=same");
            return;
        }

        String checkSql =
                "SELECT UserName FROM userpass WHERE UserName=? AND Password=?";

        String updateSql =
                "UPDATE userpass SET Password=? WHERE UserName=? AND Password=?";

        try (Connection con = DBConnection.getConnection()) {

            try (PreparedStatement check = con.prepareStatement(checkSql)) {
                check.setString(1, username);
                check.setString(2, currentPassword);

                try (ResultSet rs = check.executeQuery()) {
                    if (!rs.next()) {
                        response.sendRedirect(
                                redirect + "?passwordError=incorrect");
                        return;
                    }
                }
            }

            try (PreparedStatement update = con.prepareStatement(updateSql)) {
                update.setString(1, newPassword);
                update.setString(2, username);
                update.setString(3, currentPassword);

                if (update.executeUpdate() == 1) {
                    response.sendRedirect(
                            redirect + "?passwordSuccess=true");
                } else {
                    response.sendRedirect(
                            redirect + "?passwordError=failed");
                }
            }

        } catch (SQLException e) {
            throw new ServletException("Password update failed.", e);
        }
    }
}