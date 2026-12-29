<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Add Student</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/students.css">
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/nestora-common.css">
</head>
<body>
<div class="page">
<a class="nestora-dashboard-nav" href="${pageContext.request.contextPath}/dashboard">← Dashboard</a>
    <header class="topbar">
        <div>
            <p class="eyebrow">HOSTEL MANAGEMENT SYSTEM</p>
            <h1>Add New Student</h1>
            <p class="subtitle">Enter student details and allocate a room.</p>
        </div>
        <a class="back-btn" href="${pageContext.request.contextPath}/students">Back to Students</a>
    </header>

    <c:if test="${not empty error}">
        <div class="notice error"><c:out value="${error}"/></div>
    </c:if>

    <section class="panel">
        <form method="post" action="${pageContext.request.contextPath}/students" class="student-form">
            <input type="hidden" name="action" value="add">

            <div class="form-grid">
                <div class="field">
                    <label>Mobile Number *</label>
                    <input name="mobileNo" maxlength="10" pattern="[0-9]{10}" required
                           value="<c:out value='${student.mobileNo}'/>">
                </div>
                <div class="field">
                    <label>Student Name *</label>
                    <input name="name" required value="<c:out value='${student.name}'/>">
                </div>
                <div class="field">
                    <label>Father Name</label>
                    <input name="father" value="<c:out value='${student.father}'/>">
                </div>
                <div class="field">
                    <label>Mother Name</label>
                    <input name="mother" value="<c:out value='${student.mother}'/>">
                </div>
                <div class="field">
                    <label>Email</label>
                    <input type="email" name="email" value="<c:out value='${student.email}'/>">
                </div>
                <div class="field">
                    <label>College</label>
                    <input name="college" value="<c:out value='${student.college}'/>">
                </div>
                <div class="field">
                    <label>Aadhaar Number</label>
                    <input name="aadhaar" maxlength="12" pattern="[0-9]{12}"
                           value="<c:out value='${student.aadhaar}'/>">
                </div>
                <div class="field">
                    <label>Room Number *</label>
                    <select name="roomNo" required>
                        <option value="">Select Available Room</option>
                        <c:forEach var="r" items="${rooms}">
                            <c:if test="${r.activate eq 'Yes' and r.occupancy lt r.capacity}">
                                <option value="<c:out value='${r.number}'/>" ${student.roomNo eq r.number ? 'selected' : ''}>
                                    Room <c:out value="${r.number}"/> — ${r.occupancyLabel} occupied, ${r.availableBeds} beds free
                                </option>
                            </c:if>
                        </c:forEach>
                    </select>
                </div>
                <div class="field full">
                    <label>Address</label>
                    <textarea name="address" rows="3"><c:out value="${student.address}"/></textarea>
                </div>
            </div>
            <div class="form-actions">
                <a class="back-btn" href="${pageContext.request.contextPath}/students">Cancel</a>
                <button class="primary-btn" type="submit">Register Student</button>
            </div>
        </form>
    </section>
</div>
</body>
</html>
