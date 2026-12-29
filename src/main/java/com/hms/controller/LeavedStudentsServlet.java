package com.hms.controller;

import com.hms.dao.StudentDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/left-students")
public class LeavedStudentsServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setAttribute("students", new StudentDAO().getLeftStudents());
        request.getRequestDispatcher("/WEB-INF/views/left-students.jsp").forward(request, response);
    }
}
