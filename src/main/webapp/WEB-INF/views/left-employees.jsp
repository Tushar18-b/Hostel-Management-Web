<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Left Employees</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/employees.css">
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/nestora-common.css">
</head>
<body>
<div class="page">
<a class="nestora-dashboard-nav" href="${pageContext.request.contextPath}/dashboard">← Dashboard</a>
    <header class="topbar">
        <div>
            <p class="eyebrow">HOSTEL MANAGEMENT SYSTEM</p>
            <h1>Left Employees</h1>
            <p class="subtitle">History of employees who are no longer working.</p>
        </div>
        
    </header>
    <section class="panel">
        <div class="section-heading">
            <h2>Previous Employee Records</h2>
            <span class="count">${employees.size()} Employees</span>
        </div>
        <div class="table-wrap">
            <table>
                <thead>
                <tr><th>Mobile</th><th>Name</th><th>Email</th><th>Designation</th><th>Status</th></tr>
                </thead>
                <tbody>
                <c:forEach var="e" items="${employees}">
                    <tr>
                        <td><c:out value="${e.mobileNo}"/></td>
                        <td><strong><c:out value="${e.name}"/></strong></td>
                        <td><c:out value="${e.email}"/></td>
                        <td><c:out value="${e.designation}"/></td>
                        <td><span class="status"><c:out value="${e.status}"/></span></td>
                    </tr>
                </c:forEach>
                <c:if test="${empty employees}">
                    <tr><td colspan="5" class="empty">No left employee records found.</td></tr>
                </c:if>
                </tbody>
            </table>
        </div>
    </section>
</div>
</body>
</html>
