<%@ page import="java.util.List" %>
<%@ page import="com.hms.model.Employee" %>
<%@ page import="com.hms.model.EmployeeAdvance" %>

<%
    List<Employee> employees =
        (List<Employee>) request.getAttribute("employees");

    List<EmployeeAdvance> advances =
        (List<EmployeeAdvance>) request.getAttribute("advances");
%>

<!DOCTYPE html>
<html>
<head>
    <title>Employee Advance Management</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background: #f5f6fa;
            margin: 0;
            padding: 30px;
            color: #222;
        }
        .container {
            max-width: 1100px;
            margin: auto;
        }
        .card {
            background: white;
            padding: 25px;
            border-radius: 10px;
            margin-bottom: 25px;
            box-shadow: 0 2px 8px rgba(0,0,0,0.06);
        }
        h2 { margin-top: 0; }
        label {
            display: block;
            margin: 15px 0 7px;
            font-weight: bold;
        }
        input, select {
            width: 100%;
            padding: 11px;
            border: 1px solid #ccc;
            border-radius: 6px;
            box-sizing: border-box;
        }
        button {
            margin-top: 20px;
            padding: 12px 22px;
            border: 0;
            border-radius: 6px;
            background: #2563eb;
            color: white;
            cursor: pointer;
        }
        table {
            width: 100%;
            border-collapse: collapse;
        }
        th, td {
            padding: 13px;
            border-bottom: 1px solid #eee;
            text-align: left;
        }
        th { background: #f1f5f9; }
        .table-wrap { overflow-x: auto; }
        .back {
            display: inline-block;
            margin-bottom: 20px;
            color: #2563eb;
            text-decoration: none;
        }
    </style>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/nestora-common.css">
</head>
<body>

<div class="container">
<a class="nestora-dashboard-nav" href="${pageContext.request.contextPath}/dashboard">← Dashboard</a>

    <a class="back" href="<%= request.getContextPath() %>/employees">
        &larr; Back to Employee Management
    </a>

    <div class="card">
        <h2>Give Employee Advance</h2>

        <form method="post"
              action="<%= request.getContextPath() %>/employee-advances">

            <label>Select Employee</label>
            <select name="employeeMobileNo" required>
                <option value="">Select Employee</option>

                <% if (employees != null) {
                    for (Employee employee : employees) { %>

                    <option value="<%= employee.getMobileNo() %>">
                        <%= employee.getName() %> -
                        <%= employee.getMobileNo() %>
                    </option>

                <%  }
                   } %>
            </select>

            <label>Advance Amount (₹)</label>
            <input type="number" name="amount"
                   min="0.01" max="99999999.99"
                   step="0.01" required>

            <label>Advance Date</label>
            <input type="date" name="advanceDate" required>

            <label>Monthly Recovery Amount (₹)</label>
            <input type="number" name="monthlyRecoveryAmount"
                   min="0.01" max="99999999.99"
                   step="0.01" required>

            <label>Note (Optional)</label>
            <input type="text" name="note"
                   maxlength="255"
                   placeholder="Reason for advance">

            <button type="submit">Save Advance</button>
        </form>
    </div>

    <div class="card">
        <h2>Advance Records</h2>

        <div class="table-wrap">
            <table>
                <thead>
                    <tr>
                        <th>Employee Mobile</th>
                        <th>Advance Amount</th>
                        <th>Recovered</th>
                        <th>Pending</th>
                        <th>Monthly Recovery</th>
                        <th>Date</th>
                        <th>Note</th>
                    </tr>
                </thead>
                <tbody>

                <% if (advances != null && !advances.isEmpty()) {
                    for (EmployeeAdvance advance : advances) {
                        java.math.BigDecimal pending =
                            advance.getAmount().subtract(
                                advance.getRecoveredAmount()
                            );
                %>

                    <tr>
                        <td><%= advance.getEmployeeMobileNo() %></td>
                        <td>₹<%= advance.getAmount() %></td>
                        <td>₹<%= advance.getRecoveredAmount() %></td>
                        <td>₹<%= pending %></td>
                        <td>₹<%= advance.getMonthlyRecoveryAmount() %></td>
                        <td><%= advance.getAdvanceDate() %></td>
                        <td><%= advance.getNote() == null ? "-" : advance.getNote() %></td>
                    </tr>

                <%  }
                   } else { %>

                    <tr>
                        <td colspan="7">No advance records found.</td>
                    </tr>

                <% } %>

                </tbody>
            </table>
        </div>
    </div>

</div>
</body>
</html>