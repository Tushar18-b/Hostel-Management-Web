package com.hms.controller;

import com.hms.dao.EmployeeDAO;
import com.hms.dao.EmployeePayrollDAO;
import com.hms.model.Employee;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.time.LocalDate;
import java.util.*;

@WebServlet("/employee-payroll")
public class EmployeePayrollServlet extends HttpServlet {

    private final EmployeeDAO employeeDAO = new EmployeeDAO();
    private final EmployeePayrollDAO payrollDAO = new EmployeePayrollDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String month = request.getParameter("month");
        if (month == null || !month.matches("\\d{4}-\\d{2}")) {
            month = LocalDate.now().toString().substring(0, 7);
        }

        List<Map<String, Object>> payroll = new ArrayList<>();

        for (Employee employee : employeeDAO.getWorkingEmployees()) {
            Map<String, Object> data =
                    payrollDAO.calculateSalary(employee.getMobileNo(), month);

            if (data != null) {
                data.put("mobileNo", employee.getMobileNo());
                data.put("designation", employee.getDesignation());
                payroll.add(data);
            }
        }

        request.setAttribute("month", month);
        request.setAttribute("payroll", payroll);

        request.getRequestDispatcher(
                "/WEB-INF/views/employee-payroll.jsp"
        ).forward(request, response);
    }
}