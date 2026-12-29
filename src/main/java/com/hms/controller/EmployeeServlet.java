package com.hms.controller;

import com.hms.dao.EmployeeDAO;
import com.hms.model.Employee;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.math.BigDecimal;

@WebServlet("/employees")
public class EmployeeServlet extends HttpServlet {

    private final EmployeeDAO dao = new EmployeeDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        if ("new".equals(action)) {
            request.getRequestDispatcher("/WEB-INF/views/add-employee.jsp").forward(request, response);
            return;
        }

        if ("edit".equals(action)) {
            Employee employee = dao.getEmployeeByMobile(request.getParameter("mobileNo"));
            if (employee == null) {
                response.sendRedirect(request.getContextPath() + "/employees");
                return;
            }
            request.setAttribute("employee", employee);
            request.getRequestDispatcher("/WEB-INF/views/add-employee.jsp").forward(request, response);
            return;
        }

        if ("left".equals(action)) {
            Employee employee = dao.getEmployeeByMobile(request.getParameter("mobileNo"));
            if (employee != null) {
                employee.setStatus("Not Working");
                dao.updateEmployee(employee);
            }
            response.sendRedirect(request.getContextPath() + "/employees");
            return;
        }

        String status = request.getParameter("status");
        if ("Working".equals(status)) {
            request.setAttribute("employees", dao.getWorkingEmployees());
        } else if ("Not Working".equals(status)) {
            request.setAttribute("employees", dao.getLeftEmployees());
        } else {
            request.setAttribute("employees", dao.getAllEmployees());
        }

        request.getRequestDispatcher("/WEB-INF/views/employees.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String action = value(request, "action");
        String mobileNo = value(request, "mobileNo");
        String name = value(request, "name");
        String father = value(request, "father");
        String mother = value(request, "mother");
        String email = value(request, "email");
        String address = value(request, "address");
        String aadhaar = value(request, "aadhaar");
        String designation = value(request, "designation");
        String salaryText = value(request, "monthlySalary");

        BigDecimal salary = null;
        String error = null;

        if (mobileNo.isEmpty() || name.isEmpty() || designation.isEmpty()) {
            error = "Mobile number, name and designation are required.";
        } else if (!mobileNo.matches("\\d{10}")) {
            error = "Enter a valid 10-digit mobile number.";
        } else if (!aadhaar.isEmpty() && !aadhaar.matches("\\d{12}")) {
            error = "Enter a valid 12-digit Aadhaar number.";
        } else if (!email.isEmpty() &&
                !email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            error = "Enter a valid email address.";
        } else {
            try {
                salary = new BigDecimal(salaryText);
                if (salary.compareTo(BigDecimal.ZERO) <= 0 ||
                        salary.scale() > 2 || salary.precision() > 10) {
                    error = "Enter a valid monthly salary greater than zero (maximum 2 decimal places).";
                }
            } catch (Exception ex) {
                error = "Enter a valid monthly salary.";
            }
        }

        Employee employee = new Employee(
                mobileNo, name, father, mother, email,
                address, aadhaar, designation, "Working"
        );
        if (salary != null) employee.setMonthlySalary(salary);

        if (error != null) {
            request.setAttribute("error", error);
            request.setAttribute("employee", employee);
            request.getRequestDispatcher("/WEB-INF/views/add-employee.jsp").forward(request, response);
            return;
        }

        boolean success;
        if ("update".equals(action)) {
            Employee existing = dao.getEmployeeByMobile(mobileNo);
            if (existing == null) {
                response.sendRedirect(request.getContextPath() + "/employees");
                return;
            }
            employee.setStatus(value(request, "status"));
            success = dao.updateEmployee(employee);
        } else {
            if (dao.getEmployeeByMobile(mobileNo) != null) {
                request.setAttribute("error", "An employee with this mobile number already exists.");
                request.setAttribute("employee", employee);
                request.getRequestDispatcher("/WEB-INF/views/add-employee.jsp").forward(request, response);
                return;
            }
            success = dao.addEmployee(employee);
        }

        if (success) {
            response.sendRedirect(request.getContextPath() + "/employees");
        } else {
            request.setAttribute("error", "Unable to save employee. Please check the details.");
            request.setAttribute("employee", employee);
            request.getRequestDispatcher("/WEB-INF/views/add-employee.jsp").forward(request, response);
        }
    }

    private String value(HttpServletRequest request, String parameter) {
        String result = request.getParameter(parameter);
        return result == null ? "" : result.trim();
    }
}