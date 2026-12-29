<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>All Students</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/students.css">
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/nestora-common.css">
</head>
<body>
<div class="page">
<a class="nestora-dashboard-nav" href="${pageContext.request.contextPath}/dashboard">← Dashboard</a>
    <header class="topbar">
        <div>
            <p class="eyebrow">HOSTEL MANAGEMENT SYSTEM</p>
            <h1>All Living Students</h1>
            <p class="subtitle">Students currently registered as living in the hostel.</p>
        </div>
        
    </header>
    <section class="panel">
        <div class="section-heading">
            <h2>Student Records</h2>
            <span class="count">${students.size()} Students</span>
        </div>
        <div class="table-wrap">
            <table>
                <thead>
                <tr><th>Mobile</th><th>Name</th><th>Father</th><th>College</th><th>Room</th><th>Status</th></tr>
                </thead>
                <tbody>
                <c:forEach var="s" items="${students}">
                    <tr>
                        <td><c:out value="${s.mobileNo}"/></td>
                        <td><strong><c:out value="${s.name}"/></strong></td>
                        <td><c:out value="${s.father}"/></td>
                        <td><c:out value="${s.college}"/></td>
                        <td><c:out value="${s.roomNo}"/></td>
                        <td><span class="status"><c:out value="${s.status}"/></span></td>
                    </tr>
                </c:forEach>
                <c:if test="${empty students}">
                    <tr><td colspan="6" class="empty">No living students found.</td></tr>
                </c:if>
                </tbody>
            </table>
        </div>
    </section>
</div>
</body>
</html>
