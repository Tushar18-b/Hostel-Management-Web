package com.hms.dao;

import com.hms.model.Employee;
import com.hms.util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDAO {

    public boolean addEmployee(Employee employee) {
        String sql = "INSERT INTO employee " +
            "(mobileNo,name,father,mother,email,address,aadhaar,designation,status,monthlySalary) " +
            "VALUES (?,?,?,?,?,?,?,?,?,?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, employee.getMobileNo());
            ps.setString(2, employee.getName());
            ps.setString(3, employee.getFather());
            ps.setString(4, employee.getMother());
            ps.setString(5, employee.getEmail());
            ps.setString(6, employee.getAddress());
            ps.setString(7, employee.getAadhaar());
            ps.setString(8, employee.getDesignation());
            ps.setString(9, "Working");
            ps.setBigDecimal(10, employee.getMonthlySalary());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Employee> getAllEmployees() { return getEmployeesByStatus(null); }
    public List<Employee> getWorkingEmployees() { return getEmployeesByStatus("Working"); }
    public List<Employee> getLeftEmployees() { return getEmployeesByStatus("Not Working"); }

    private List<Employee> getEmployeesByStatus(String status) {
        List<Employee> employees = new ArrayList<>();
        String sql = "SELECT * FROM employee" +
                (status == null ? "" : " WHERE status=?");

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            if (status != null) ps.setString(1, status);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) employees.add(mapEmployee(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return employees;
    }

    public Employee getEmployeeByMobile(String mobileNo) {
        String sql = "SELECT * FROM employee WHERE mobileNo=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, mobileNo);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapEmployee(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    private Employee mapEmployee(ResultSet rs) throws SQLException {
        Employee e = new Employee(
            rs.getString("mobileNo"), rs.getString("name"),
            rs.getString("father"), rs.getString("mother"),
            rs.getString("email"), rs.getString("address"),
            rs.getString("aadhaar"), rs.getString("designation"),
            rs.getString("status")
        );
        e.setMonthlySalary(rs.getBigDecimal("monthlySalary"));
        return e;
    }

    public boolean updateEmployee(Employee employee) {
        String sql = "UPDATE employee SET name=?,father=?,mother=?,email=?," +
                "address=?,aadhaar=?,designation=?,status=?,monthlySalary=? WHERE mobileNo=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, employee.getName());
            ps.setString(2, employee.getFather());
            ps.setString(3, employee.getMother());
            ps.setString(4, employee.getEmail());
            ps.setString(5, employee.getAddress());
            ps.setString(6, employee.getAadhaar());
            ps.setString(7, employee.getDesignation());
            ps.setString(8, employee.getStatus());
            ps.setBigDecimal(9, employee.getMonthlySalary());
            ps.setString(10, employee.getMobileNo());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean deleteEmployee(String mobileNo) {
        String sql = "DELETE FROM employee WHERE mobileNo=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, mobileNo);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public int getTotalEmployees() {
        String sql = "SELECT COUNT(*) FROM employee";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }
}