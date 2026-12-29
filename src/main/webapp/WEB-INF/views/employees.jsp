<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Employee Management | Nestora</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/employees.css">
    <style>
        .management-cards {
            display: grid;
            grid-template-columns: repeat(2, minmax(0, 1fr));
            gap: 20px;
            margin: 25px 0 30px;
        }
        .management-card {
            display: flex;
            align-items: center;
            justify-content: space-between;
            gap: 20px;
            flex-wrap: wrap;
            padding: 25px 30px;
            border-radius: 16px;
            min-height: 130px;
            box-sizing: border-box;
            color: white;
        }
        .attendance-card {
            background: linear-gradient(120deg,#4035bd,#8060e8);
            box-shadow: 0 8px 22px rgba(64,53,189,.18);
        }
        .payroll-card {
            background: linear-gradient(120deg,#147d72,#29aa91);
            box-shadow: 0 8px 22px rgba(20,125,114,.15);
        }
        .management-card h2 {
            margin: 0 0 8px;
            color: white;
            font-size: 21px;
        }
        .management-card p {
            margin: 0;
            color: #f0f0f0;
        }
        .management-card a {
            display: inline-block;
            background: white;
            padding: 13px 23px;
            border-radius: 9px;
            text-decoration: none;
            font-weight: 700;
            white-space: nowrap;
        }
        .attendance-card a { color: #5142c8; }
        .payroll-card a { color: #147d72; }

        @media (max-width: 850px) {
            .management-cards {
                grid-template-columns: 1fr;
            }
        }
    </style>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/nestora-common.css">
</head>
<body>

<div class="page">

    <a class="nestora-dashboard-nav" href="${pageContext.request.contextPath}/dashboard">← Dashboard</a>
<header class="topbar">
        <div>
            <span class="eyebrow">NESTORA / MANAGEMENT</span>
            <h1>Employee Management</h1>
            <p>Manage your hostel workforce in one place.</p>
        </div>
        <a class="primary-btn" href="${pageContext.request.contextPath}/employees?action=new">
            + Add Employee
        </a>
    </header>

    <div class="management-cards">

        <div class="management-card attendance-card">
            <div>
                <h2>Employee Attendance</h2>
                <p>Mark and manage daily attendance of your hostel staff.</p>
            </div>
            <a href="${pageContext.request.contextPath}/employee-attendance">
                Manage Attendance &rarr;
            </a>
        </div>

        <div class="management-card payroll-card">
            <div>
                <h2>Salary &amp; Payroll</h2>
                <p>Monthly salary, attendance deductions and advance recovery.</p>
            </div>
            <a href="${pageContext.request.contextPath}/employee-payroll">
                Manage Payroll &rarr;
            </a>
        </div>

    </div>

    <nav class="tabs">
        <a href="${pageContext.request.contextPath}/employees">All Employees</a>
        <a href="${pageContext.request.contextPath}/employees?status=Working">Working</a>
        <a href="${pageContext.request.contextPath}/employees?status=Not%20Working">Left Employees</a>
    </nav>

    <section class="panel">

        <div class="panel-heading">
            <div>
                <h2>Employee Records</h2>
                <p>Employee information and employment status</p>
            </div>
            <span class="count">${employees.size()} Records</span>
        </div>

        <div class="table-wrap">
            <table>
                <thead>
                <tr>
                    <th>EMPLOYEE</th>
                    <th>MOBILE</th>
                    <th>EMAIL</th>
                    <th>DESIGNATION</th>
                    <th>STATUS</th>
                    <th>ACTIONS</th>
                </tr>
                </thead>
                <tbody>
                <c:forEach var="e" items="${employees}">
                    <tr>
                        <td><strong>${e.name}</strong></td>
                        <td>${e.mobileNo}</td>
                        <td>${e.email}</td>
                        <td>${e.designation}</td>
                        <td>
                            <span class="${e.status == 'Working' ? 'status-working' : 'status-left'}">
                                ${e.status}
                            </span>
                        </td>
                        <td class="actions">
                            <a href="${pageContext.request.contextPath}/employees?action=edit&mobileNo=${e.mobileNo}">Edit</a>
                            <c:if test="${e.status == 'Working'}">
                                <a class="left-link"
                                   href="${pageContext.request.contextPath}/employees?action=left&mobileNo=${e.mobileNo}"
                                   onclick="return confirm('Mark this employee as left?')">Mark Left</a>
                            </c:if>
                        </td>
                    </tr>
                </c:forEach>
                </tbody>
            </table>
        </div>

        <c:if test="${empty employees}">
            <div class="empty">
                <div>👥</div>
                <h3>No employee records found</h3>
                <p>Add your first employee to get started.</p>
                <a class="primary-btn" href="${pageContext.request.contextPath}/employees?action=new">
                    Add Employee
                </a>
            </div>
        </c:if>

    </section>

    

</div>
</body>
</html>