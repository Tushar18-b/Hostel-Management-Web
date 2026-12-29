
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Student Management</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/students.css">
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/nestora-common.css">
</head>
<body>

<div class="page">

    <a class="nestora-dashboard-nav" href="${pageContext.request.contextPath}/dashboard">← Dashboard</a>
<header class="topbar">
        <div>
            <p class="eyebrow">HOSTEL MANAGEMENT SYSTEM</p>
            <h1>Student Management</h1>
            <p class="subtitle">Manage student records and hostel admissions.</p>
        </div>

        <div class="actions">
            

            <a class="primary-btn" href="${pageContext.request.contextPath}/students?action=new">
                + Add Student
            </a>
        </div>
    </header>

    <c:if test="${not empty error}">
        <div class="notice error">
            <c:out value="${error}"/>
        </div>
    </c:if>

    <section class="panel">

        <div class="section-heading">
            <div>
                <h2>Student Records</h2>
                <p>View all students or filter by their current status.</p>
            </div>

            <span class="count">${students.size()} Records</span>
        </div>

        <!-- Student Filters -->
        <nav class="filters">

            <a href="${pageContext.request.contextPath}/students">
                All Students
            </a>

            <a href="${pageContext.request.contextPath}/students?status=living">
                Living
            </a>

            <!-- Updated Left Students Link -->
            <a href="${pageContext.request.contextPath}/left-students">
                Left Students
            </a>

        </nav>

        <div class="table-wrap">

            <table>

                <thead>
                <tr>
                    <th>Mobile</th>
                    <th>Name</th>
                    <th>College</th>
                    <th>Room</th>
                    <th>Status</th>
                    <th>Actions</th>
                </tr>
                </thead>

                <tbody>

                <c:forEach var="s" items="${students}">

                    <tr>

                        <td>
                            <c:out value="${s.mobileNo}"/>
                        </td>

                        <td>
                            <strong>
                                <c:out value="${s.name}"/>
                            </strong>
                        </td>

                        <td>
                            <c:out value="${s.college}"/>
                        </td>

                        <td>
                            <c:out value="${s.roomNo}"/>
                        </td>

                        <td>
                            <span class="status ${s.status eq 'leaved' ? 'status-left' : 'status-living'}">
                                <c:out value="${s.status}"/>
                            </span>
                        </td>

                        <td class="actions">

                            <a class="small-btn"
                               href="${pageContext.request.contextPath}/students?action=edit&mobileNo=${s.mobileNo}">
                                Edit
                            </a>

                            <c:if test="${s.status eq 'living'}">

                                <form method="post"
                                      action="${pageContext.request.contextPath}/students"
                                      onsubmit="return confirm('Mark this student as left?');">

                                    <input type="hidden" name="action" value="left">

                                    <input type="hidden"
                                           name="mobileNo"
                                           value="<c:out value='${s.mobileNo}'/>">

                                    <button class="delete-btn" type="submit">
                                        Mark Left
                                    </button>

                                </form>

                            </c:if>

                        </td>

                    </tr>

                </c:forEach>

                <c:if test="${empty students}">
                    <tr>
                        <td colspan="6" class="empty">
                            No student records found.
                        </td>
                    </tr>
                </c:if>

                </tbody>

            </table>

        </div>

    </section>

</div>

</body>
</html>
