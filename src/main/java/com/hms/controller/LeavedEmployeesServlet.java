package com.hms.controller;

import com.hms.dao.EmployeeDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/left-employees")
public class LeavedEmployeesServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setAttribute("employees", new EmployeeDAO().getLeftEmployees());
        request.getRequestDispatcher("/WEB-INF/views/left-employees.jsp").forward(request, response);
    }
}
