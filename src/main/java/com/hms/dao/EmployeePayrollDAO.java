package com.hms.dao;

import com.hms.util.DBConnection;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.*;
import java.time.YearMonth;
import java.util.HashMap;
import java.util.Map;

public class EmployeePayrollDAO {

    private static final BigDecimal ZERO = BigDecimal.ZERO;

    public Map<String, Object> calculateSalary(String mobileNo, String month) {

        if (month == null || !month.matches("\\d{4}-\\d{2}")) {
            return null;
        }

        YearMonth yearMonth;
        try {
            yearMonth = YearMonth.parse(month);
        } catch (Exception e) {
            return null;
        }

        Map<String, Object> result = new HashMap<>();

        BigDecimal salary;
        int absentDays = 0;
        BigDecimal pendingAdvance = ZERO;
        BigDecimal monthlyRecovery = ZERO;

        try (Connection con = DBConnection.getConnection()) {

            String employeeSql =
                    "SELECT name, monthlySalary FROM employee " +
                    "WHERE mobileNo = ? AND status = 'Working'";

            try (PreparedStatement ps = con.prepareStatement(employeeSql)) {
                ps.setString(1, mobileNo);

                try (ResultSet rs = ps.executeQuery()) {
                    if (!rs.next()) return null;

                    result.put("name", rs.getString("name"));
                    salary = rs.getBigDecimal("monthlySalary");

                    if (salary == null) salary = ZERO;
                }
            }

            String attendanceSql =
                    "SELECT COUNT(*) FROM employee_attendance " +
                    "WHERE employeeMobileNo = ? " +
                    "AND attendanceDate >= ? AND attendanceDate < ? " +
                    "AND attendanceStatus = 'Absent'";

            try (PreparedStatement ps = con.prepareStatement(attendanceSql)) {
                ps.setString(1, mobileNo);
                ps.setDate(2, Date.valueOf(yearMonth.atDay(1)));
                ps.setDate(3, Date.valueOf(yearMonth.plusMonths(1).atDay(1)));

                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) absentDays = rs.getInt(1);
                }
            }

            String advanceSql =
                    "SELECT COALESCE(SUM(amount - recoveredAmount), 0), " +
                    "COALESCE(SUM(LEAST(monthlyRecoveryAmount, " +
                    "amount - recoveredAmount)), 0) " +
                    "FROM employee_advances " +
                    "WHERE employeeMobileNo = ? AND amount > recoveredAmount";

            try (PreparedStatement ps = con.prepareStatement(advanceSql)) {
                ps.setString(1, mobileNo);

                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        pendingAdvance = rs.getBigDecimal(1);
                        monthlyRecovery = rs.getBigDecimal(2);
                    }
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }

        if (pendingAdvance == null) pendingAdvance = ZERO;
        if (monthlyRecovery == null) monthlyRecovery = ZERO;

        int daysInMonth = yearMonth.lengthOfMonth();

        BigDecimal dailySalary = salary.divide(
                BigDecimal.valueOf(daysInMonth), 4, RoundingMode.HALF_UP);

        BigDecimal attendanceDeduction = dailySalary.multiply(
                BigDecimal.valueOf(absentDays))
                .setScale(2, RoundingMode.HALF_UP);

        if (attendanceDeduction.compareTo(salary) > 0) {
            attendanceDeduction = salary;
        }

        BigDecimal afterAttendance = salary.subtract(attendanceDeduction);

        BigDecimal advanceDeduction = monthlyRecovery.min(afterAttendance);
        BigDecimal netSalary = afterAttendance.subtract(advanceDeduction);

        result.put("monthlySalary", salary);
        result.put("absentDays", absentDays);
        result.put("daysInMonth", daysInMonth);
        result.put("attendanceDeduction", attendanceDeduction);
        result.put("pendingAdvance", pendingAdvance);
        result.put("advanceDeduction", advanceDeduction);
        result.put("netSalary", netSalary);

        return result;
    }
}