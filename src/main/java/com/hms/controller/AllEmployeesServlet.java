package com.hms.controller;

import com.hms.dao.EmployeeDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/all-employees")
public class AllEmployeesServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setAttribute("employees", new EmployeeDAO().getWorkingEmployees());
        request.getRequestDispatcher("/WEB-INF/views/all-employees.jsp").forward(request, response);
    }
}
