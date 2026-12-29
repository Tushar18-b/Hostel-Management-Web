<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Employee Payments | Hostel Management</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/employees.css">
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/nestora-common.css">
</head>
<body>
<div class="page">
<a class="nestora-dashboard-nav" href="${pageContext.request.contextPath}/dashboard">← Dashboard</a>

    <header class="topbar">
        <div>
            <p class="eyebrow">HOSTEL MANAGEMENT SYSTEM</p>
            <h1>Employee Salary Payment</h1>
            <p class="subtitle">Manage monthly salary payment records.</p>
        </div>
        
    </header>

    <c:if test="${param.success eq '1'}">
        <div class="notice success">Salary payment record saved successfully.</div>
    </c:if>
    <c:if test="${not empty error}">
        <div class="notice error"><c:out value="${error}"/></div>
    </c:if>

    <section class="panel">
        <h2>Search Working Employee</h2>
        <form method="get" action="${pageContext.request.contextPath}/payments" class="search-form">
            <div class="field">
                <label for="mobileNo">Mobile Number</label>
                <input id="mobileNo" name="mobileNo" type="text" maxlength="10"
                       pattern="[0-9]{10}" placeholder="Enter 10-digit mobile number"
                       value="<c:out value='${param.mobileNo}'/>" required>
            </div>
            <button type="submit" class="primary-btn">Search Employee</button>
        </form>
    </section>

    <c:if test="${not empty employee}">
        <section class="panel">
            <h2>Employee Details</h2>
            <div class="details-grid">
                <div><span>Mobile Number</span><strong><c:out value="${employee.mobileNo}"/></strong></div>
                <div><span>Name</span><strong><c:out value="${employee.employeeName}"/></strong></div>
                <div><span>Email</span><strong><c:out value="${employee.email}"/></strong></div>
                <div><span>Designation</span><strong><c:out value="${employee.designation}"/></strong></div>
            </div>
        </section>

        <section class="panel">
            <h2>Record Salary Payment</h2>

            <c:choose>
                <c:when test="${alreadyPaid}">
                    <div class="notice success">
                        Payment already recorded for <c:out value="${employee.month}"/>.
                    </div>
                </c:when>
                <c:otherwise>
                    <form method="post" action="${pageContext.request.contextPath}/payments" class="search-form">
                        <input type="hidden" name="mobileNo" value="<c:out value='${employee.mobileNo}'/>">

                        <div class="field">
                            <label>Month</label>
                            <input name="month" value="<c:out value='${employee.month}'/>" readonly>
                        </div>

                        <div class="field">
                            <label>Payment Amount (₹)</label>
                            <input name="amount" type="number" min="1" step="0.01"
                                   value="<c:out value='${employee.amount}'/>" required>
                        </div>

                        <button type="submit" class="primary-btn">Save Payment</button>
                    </form>
                </c:otherwise>
            </c:choose>
        </section>

        <section class="panel">
            <h2>Previous Payment Records</h2>
            <div class="table-wrap">
                <table>
                    <thead>
                    <tr><th>Month</th><th>Payment Amount</th></tr>
                    </thead>
                    <tbody>
                    <c:forEach var="payment" items="${payments}">
                        <tr>
                            <td><c:out value="${payment.month}"/></td>
                            <td>₹ <c:out value="${payment.amount}"/></td>
                        </tr>
                    </c:forEach>
                    <c:if test="${empty payments}">
                        <tr><td colspan="2">No previous payment records found.</td></tr>
                    </c:if>
                    </tbody>
                </table>
            </div>
        </section>
    </c:if>
</div>
</body>
</html>
