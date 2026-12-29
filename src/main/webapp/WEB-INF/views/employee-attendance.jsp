<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.*" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Employee Attendance | Nestora</title>
<style>
*{box-sizing:border-box}
body{margin:0;padding:35px;background:#f4f5fc;font-family:Arial,sans-serif;color:#20243a}
.container{max-width:1100px;margin:auto}
.header{display:flex;justify-content:space-between;align-items:center;flex-wrap:wrap;gap:15px;margin-bottom:25px}
h1{margin:0 0 8px;font-size:28px}
.sub{color:#7d8498;margin:0}
.back{color:#4358d6;text-decoration:none;font-weight:bold}
.card{background:white;padding:24px;border-radius:14px;margin-bottom:22px;box-shadow:0 4px 18px #1725540c}
.date-form{display:flex;gap:12px;align-items:end;flex-wrap:wrap}
label{display:block;font-size:13px;font-weight:bold;margin-bottom:8px}
input[type=date],select{padding:11px;border:1px solid #dfe2eb;border-radius:8px;background:white;font-size:14px}
button{border:0;border-radius:8px;padding:12px 20px;background:#4058d6;color:white;font-weight:bold;cursor:pointer}
button:hover{background:#3046bd}
table{width:100%;border-collapse:collapse}
th,td{text-align:left;padding:15px 12px;border-bottom:1px solid #edf0f5}
th{background:#f7f8fc;color:#626b80;font-size:13px}
td{font-size:14px}
select{min-width:140px}
.success{padding:13px;background:#e8f8ee;color:#187542;border-radius:8px;margin-bottom:18px}
.empty{text-align:center;padding:35px;color:#7d8498}
.footer{display:flex;justify-content:flex-end;margin-top:20px}
@media(max-width:650px){body{padding:15px}.card{padding:15px;overflow-x:auto}table{min-width:600px}}
</style>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/nestora-common.css">
</head>
<body>
<div class="container">
    <a class="nestora-dashboard-nav" href="${pageContext.request.contextPath}/dashboard">← Dashboard</a>
<div class="header">
        <div>
            <h1>Employee Attendance</h1>
            <p class="sub">Manage daily staff attendance</p>
        </div>
        
    </div>

    <% if ("1".equals(request.getParameter("success"))) { %>
        <div class="success">Attendance saved successfully!</div>
    <% } %>

    <div class="card">
        <form class="date-form" method="get" action="${pageContext.request.contextPath}/employee-attendance">
            <div>
                <label for="date">Select Attendance Date</label>
                <input type="date" id="date" name="date"
                       value="<%= request.getAttribute("selectedDate") %>" required>
            </div>
            <button type="submit">View Attendance</button>
        </form>
    </div>

    <div class="card">
        <h3>Working Employees</h3>
        <form method="post" action="${pageContext.request.contextPath}/employee-attendance">
            <input type="hidden" name="date" value="<%= request.getAttribute("selectedDate") %>">

            <%
                List<Map<String,Object>> employees =
                    (List<Map<String,Object>>) request.getAttribute("employees");
                if (employees != null && !employees.isEmpty()) {
            %>
            <table>
                <thead>
                    <tr>
                        <th>Employee Name</th>
                        <th>Mobile Number</th>
                        <th>Designation</th>
                        <th>Attendance Status</th>
                    </tr>
                </thead>
                <tbody>
                <% for (Map<String,Object> employee : employees) {
                    String mobile = String.valueOf(employee.get("mobileNo"));
                    String status = String.valueOf(employee.get("status"));
                %>
                    <tr>
                        <td><strong><%= employee.get("name") %></strong></td>
                        <td><%= mobile %></td>
                        <td><%= employee.get("designation") %></td>
                        <td>
                            <select name="status_<%= mobile %>" required>
                                <option value="Present" <%= "Present".equals(status) ? "selected" : "" %>>Present</option>
                                <option value="Absent" <%= "Absent".equals(status) ? "selected" : "" %>>Absent</option>
                                <option value="Leave" <%= "Leave".equals(status) ? "selected" : "" %>>Leave</option>
                                <option value="" disabled <%= "Not Marked".equals(status) ? "selected" : "" %>>Select Status</option>
                            </select>
                        </td>
                    </tr>
                <% } %>
                </tbody>
            </table>
            <div class="footer">
                <button type="submit">Save Attendance</button>
            </div>
            <% } else { %>
                <div class="empty">No working employees found. Add employees first.</div>
            <% } %>
        </form>
    </div>
</div>
</body>
</html>