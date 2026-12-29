<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.*" %>
<%@ page import="java.math.BigDecimal" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Employee Payroll | Nestora</title>
<style>
*{box-sizing:border-box}
body{margin:0;padding:35px;background:#f4f5fc;font-family:Arial,sans-serif;color:#20243a}
.container{max-width:1250px;margin:auto}
.header{display:flex;justify-content:space-between;align-items:center;flex-wrap:wrap;gap:15px;margin-bottom:25px}
h1{margin:0 0 8px;font-size:28px}
.sub{color:#7d8498;margin:0}
a{color:#4058d6;text-decoration:none;font-weight:bold}
.card{background:white;padding:24px;border-radius:14px;margin-bottom:22px;box-shadow:0 4px 18px #1725540c}
button{border:0;border-radius:8px;padding:12px 20px;background:#4058d6;color:white;font-weight:bold;cursor:pointer}
input{padding:11px;border:1px solid #dfe2eb;border-radius:8px}
table{width:100%;border-collapse:collapse;min-width:850px}
th,td{text-align:left;padding:14px 12px;border-bottom:1px solid #edf0f5}
th{background:#f7f8fc;color:#626b80;font-size:12px}
td{font-size:13px}
.amount{font-weight:bold;color:#187542}
.note{font-size:13px;color:#7d8498;margin-top:18px}
.table-wrap{overflow-x:auto}
@media(max-width:650px){body{padding:15px}.card{padding:15px}}
</style>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/nestora-common.css">
</head>
<body>
<div class="container">
    <a class="nestora-dashboard-nav" href="${pageContext.request.contextPath}/dashboard">← Dashboard</a>
<div class="header">
        <div>
            <h1>Employee Payroll</h1>
            <p class="sub">Monthly salary calculation and attendance deductions</p>
        </div>
        <a href="${pageContext.request.contextPath}/employees">← Employee Management</a>
    </div>

    <div class="card">
        <form method="get" action="${pageContext.request.contextPath}/employee-payroll">
            <label for="month"><strong>Select Salary Month</strong></label>
            &nbsp;
            <input type="month" id="month" name="month"
                   value="<%= request.getAttribute("month") %>" required>
            &nbsp;
            <button type="submit">Calculate Payroll</button>
        </form>
    </div>

    <div class="card">
        <h3>Monthly Salary Details</h3>
        <div class="table-wrap">
        <table>
            <thead>
                <tr>
                    <th>Employee</th>
                    <th>Designation</th>
                    <th>Monthly Salary</th>
                    <th>Absent Days</th>
                    <th>Attendance Deduction</th>
                    <th>Pending Advance</th>
                    <th>Advance Recovery</th>
                    <th>Net Payable</th>
                </tr>
            </thead>
            <tbody>
            <%
                List<Map<String,Object>> payroll =
                    (List<Map<String,Object>>) request.getAttribute("payroll");

                if (payroll != null && !payroll.isEmpty()) {
                    for (Map<String,Object> item : payroll) {
            %>
                <tr>
                    <td>
                        <strong><%= item.get("name") %></strong><br>
                        <small><%= item.get("mobileNo") %></small>
                    </td>
                    <td><%= item.get("designation") %></td>
                    <td>₹<%= item.get("monthlySalary") %></td>
                    <td><%= item.get("absentDays") %></td>
                    <td>₹<%= item.get("attendanceDeduction") %></td>
                    <td>₹<%= item.get("pendingAdvance") %></td>
                    <td>₹<%= item.get("advanceDeduction") %></td>
                    <td class="amount">₹<%= item.get("netSalary") %></td>
                </tr>
            <%
                    }
                } else {
            %>
                <tr><td colspan="8" style="text-align:center;padding:35px">
                    No working employees found.
                </td></tr>
            <% } %>
            </tbody>
        </table>
        </div>
        <p class="note">
            Salary deduction uses the actual number of calendar days in the selected month. Only recorded Absent days
            are deducted. Leave is not deducted automatically.
            Advance recovery shown here is a calculation, not yet a payment.
        </p>
    </div>
</div>
</body>
</html>