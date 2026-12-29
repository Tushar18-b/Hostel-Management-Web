
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Left Students</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/students.css">

    <style>
        .delete-btn {
            background: #dc3545;
            color: white;
            border: none;
            padding: 9px 14px;
            border-radius: 7px;
            cursor: pointer;
            font-weight: 600;
        }

        .delete-btn:hover {
            background: #b02a37;
        }

        .message {
            padding: 12px 16px;
            margin-bottom: 18px;
            border-radius: 8px;
            background: #e7f8ef;
            color: #168456;
            border: 1px solid #c9efdc;
        }
    </style>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/nestora-common.css">
</head>

<body>

<div class="page">
<a class="nestora-dashboard-nav" href="${pageContext.request.contextPath}/dashboard">← Dashboard</a>

    <header class="topbar">
        <div>
            <p class="eyebrow">HOSTEL MANAGEMENT SYSTEM</p>
            <h1>Left Students</h1>
            <p class="subtitle">
                History of students who have checked out of the hostel.
            </p>
        </div>

        
    </header>

    <section class="panel">

        <div class="section-heading">
            <h2>Previous Student Records</h2>
            <span class="count">${students.size()} Students</span>
        </div>

        <!-- Success / Error Message -->
        <c:if test="${not empty sessionScope.studentMessage}">
            <div class="message">
                <c:out value="${sessionScope.studentMessage}"/>
            </div>
            <c:remove var="studentMessage" scope="session"/>
        </c:if>

        <div class="table-wrap">

            <table>

                <thead>
                <tr>
                    <th>Mobile</th>
                    <th>Name</th>
                    <th>Father</th>
                    <th>College</th>
                    <th>Room</th>
                    <th>Status</th>
                    <th>Action</th>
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
                            <c:out value="${s.father}"/>
                        </td>

                        <td>
                            <c:out value="${s.college}"/>
                        </td>

                        <td>
                            <c:out value="${s.roomNo}"/>
                        </td>

                        <td>
                            <span class="status">
                                <c:out value="${s.status}"/>
                            </span>
                        </td>

                        <td>

                            <form method="post"
                                  action="${pageContext.request.contextPath}/students"
                                  onsubmit="return confirmDelete('${s.name}');">

                                <input type="hidden"
                                       name="action"
                                       value="delete">

                                <input type="hidden"
                                       name="mobileNo"
                                       value="<c:out value='${s.mobileNo}'/>">

                                <button type="submit" class="delete-btn">
                                    Delete Permanently
                                </button>

                            </form>

                        </td>

                    </tr>

                </c:forEach>

                <c:if test="${empty students}">
                    <tr>
                        <td colspan="7" class="empty">
                            No left student records found.
                        </td>
                    </tr>
                </c:if>

                </tbody>

            </table>

        </div>

    </section>

</div>

<script>
    function confirmDelete(studentName) {

        return confirm(
            "Are you sure you want to permanently delete " +
            studentName +
            "?\n\nThis action cannot be undone. Attendance history will also be deleted."
        );
    }
</script>

</body>
</html>
