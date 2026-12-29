
package com.hms.controller;

import com.hms.dao.StudentDAO;
import com.hms.dao.RoomDAO;
import com.hms.model.Student;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/students")
public class StudentServlet extends HttpServlet {

    private final StudentDAO dao = new StudentDAO();
    private final RoomDAO roomDAO = new RoomDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        if ("new".equals(action)) {
            request.setAttribute("rooms", roomDAO.getAllRooms());
            request.getRequestDispatcher("/WEB-INF/views/add-student.jsp")
                    .forward(request, response);
            return;
        }

        if ("edit".equals(action)) {
            Student student = dao.getStudentByMobile(
                    request.getParameter("mobileNo")
            );

            if (student == null) {
                response.sendRedirect(request.getContextPath() + "/students");
                return;
            }

            request.setAttribute("student", student);
            request.getRequestDispatcher("/WEB-INF/views/update-student.jsp")
                    .forward(request, response);
            return;
        }

        if ("left".equals(action)) {
            dao.markStudentLeft(request.getParameter("mobileNo"));
            response.sendRedirect(request.getContextPath() + "/students");
            return;
        }

        String status = request.getParameter("status");

        if ("living".equals(status)) {
            request.setAttribute("students", dao.getLivingStudents());
        } else if ("leaved".equals(status)) {
            request.setAttribute("students", dao.getLeftStudents());
        } else {
            request.setAttribute("students", dao.getAllStudents());
        }

        request.getRequestDispatcher("/WEB-INF/views/students.jsp")
                .forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String action = request.getParameter("action");

        // Mark student as left
        if ("left".equals(action)) {

            String mobileNo = value(request, "mobileNo");
            boolean success = dao.markStudentLeft(mobileNo);

            if (!success) {
                request.getSession().setAttribute(
                        "studentMessage",
                        "Unable to mark student as left."
                );
            } else {
                request.getSession().setAttribute(
                        "studentMessage",
                        "Student checked out successfully."
                );
            }

            response.sendRedirect(request.getContextPath() + "/students");
            return;
        }

        // Permanently delete left student
        if ("delete".equals(action)) {

            String mobileNo = value(request, "mobileNo");

            boolean success = dao.permanentlyDeleteLeftStudent(mobileNo);

            if (success) {
                request.getSession().setAttribute(
                        "studentMessage",
                        "Student permanently deleted successfully."
                );
            } else {
                request.getSession().setAttribute(
                        "studentMessage",
                        "Unable to delete student. Only left students can be deleted."
                );
            }

            response.sendRedirect(
                    request.getContextPath() + "/left-students"
            );
            return;
        }

        // Create student object
        Student student = new Student(
                value(request, "mobileNo"),
                value(request, "name"),
                value(request, "father"),
                value(request, "mother"),
                value(request, "email"),
                value(request, "address"),
                value(request, "college"),
                value(request, "aadhaar"),
                value(request, "roomNo"),
                "living"
        );

        String error = validate(student, action);

        if (error != null) {
            request.setAttribute("error", error);
            request.setAttribute("student", student);
            request.setAttribute("rooms", roomDAO.getAllRooms());

            String page = "update".equals(action)
                    ? "/WEB-INF/views/update-student.jsp"
                    : "/WEB-INF/views/add-student.jsp";

            request.getRequestDispatcher(page).forward(request, response);
            return;
        }

        boolean success;

        // Update existing student
        if ("update".equals(action)) {

            success = dao.updateStudent(student);

        } else {

            // Check duplicate mobile number
            if (dao.getStudentByMobile(student.getMobileNo()) != null) {

                request.setAttribute(
                        "error",
                        "This mobile number is already registered."
                );

                request.setAttribute("student", student);
                request.setAttribute("rooms", roomDAO.getAllRooms());

                request.getRequestDispatcher(
                        "/WEB-INF/views/add-student.jsp"
                ).forward(request, response);

                return;
            }

            success = dao.addStudent(student);
        }

        if (success) {

            response.sendRedirect(request.getContextPath() + "/students");

        } else {

            request.setAttribute(
                    "error",
                    "Unable to save student. Check the room availability and details."
            );

            request.setAttribute("student", student);
            request.setAttribute("rooms", roomDAO.getAllRooms());

            String page = "update".equals(action)
                    ? "/WEB-INF/views/update-student.jsp"
                    : "/WEB-INF/views/add-student.jsp";

            request.getRequestDispatcher(page).forward(request, response);
        }
    }

    // Validate student details
    private String validate(Student s, String action) {

        if (s.getMobileNo().isEmpty()
                || !s.getMobileNo().matches("\\d{10}")) {
            return "Enter a valid 10-digit mobile number.";
        }

        if (s.getName().isEmpty()) {
            return "Student name is required.";
        }

        if (!s.getEmail().isEmpty()
                && !s.getEmail().matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            return "Enter a valid email address.";
        }

        if (!s.getAadhaar().isEmpty()
                && !s.getAadhaar().matches("\\d{12}")) {
            return "Aadhaar must contain 12 digits.";
        }

        if (!"update".equals(action) && s.getRoomNo().isEmpty()) {
            return "Please select a room.";
        }

        return null;
    }

    // Get request parameter safely
    private String value(HttpServletRequest request, String key) {

        String v = request.getParameter(key);

        return v == null ? "" : v.trim();
    }
}
