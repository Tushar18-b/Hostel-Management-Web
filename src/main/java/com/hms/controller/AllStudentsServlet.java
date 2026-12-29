package com.hms.controller;

import com.hms.dao.StudentDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/all-students")
public class AllStudentsServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setAttribute("students", new StudentDAO().getLivingStudents());
        request.getRequestDispatcher("/WEB-INF/views/all-students.jsp").forward(request, response);
    }
}
