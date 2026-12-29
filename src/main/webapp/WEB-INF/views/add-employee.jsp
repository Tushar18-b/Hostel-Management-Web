<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Employee Form | Nestora</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/employees.css">
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/nestora-common.css">
</head>
<body>
<div class="page form-page">
<a class="nestora-dashboard-nav" href="${pageContext.request.contextPath}/dashboard">← Dashboard</a>
    <a class="back-link" href="${pageContext.request.contextPath}/employees">&larr; Back to Employees</a>

    <section class="form-panel">
        <div class="form-heading">
            <span class="eyebrow">NESTORA / EMPLOYEE</span>
            <h1>${empty employee ? 'Add New Employee' : 'Update Employee'}</h1>
            <p>Enter the employee details below.</p>
        </div>

        <c:if test="${not empty error}">
            <div class="error">${error}</div>
        </c:if>

        <form method="post" action="${pageContext.request.contextPath}/employees">
            <input type="hidden" name="action" value="${empty employee ? 'add' : 'update'}">

            <div class="form-grid">
                <div class="field">
                    <label>Mobile Number</label>
                    <input name="mobileNo" value="${employee.mobileNo}" required pattern="[0-9]{10}" maxlength="10"
                           ${empty employee ? '' : 'readonly'}>
                </div>
                <div class="field">
                    <label>Employee Name</label>
                    <input name="name" value="${employee.name}" required>
                </div>
                <div class="field">
                    <label>Father's Name</label>
                    <input name="father" value="${employee.father}" required>
                </div>
                <div class="field">
                    <label>Mother's Name</label>
                    <input name="mother" value="${employee.mother}" required>
                </div>
                <div class="field">
                    <label>Email Address</label>
                    <input type="email" name="email" value="${employee.email}" required>
                </div>
                <div class="field">
                    <label>Aadhaar Number</label>
                    <input name="aadhaar" value="${employee.aadhaar}" required pattern="[0-9]{12}" maxlength="12">
                </div>
                <div class="field full">
                    <label>Designation</label>
                    <select name="designation" required>
                        <option value="" disabled ${empty employee ? 'selected' : ''}>Select Designation</option>
                        <option value="Warden" ${employee.designation == 'Warden' ? 'selected' : ''}>Warden</option>
                        <option value="Security Guard" ${employee.designation == 'Security Guard' ? 'selected' : ''}>Security Guard</option>
                        <option value="Maintenance Staff" ${employee.designation == 'Maintenance Staff' ? 'selected' : ''}>Maintenance Staff</option>
                        <option value="Cleaner" ${employee.designation == 'Cleaner' ? 'selected' : ''}>Cleaner</option>
                    </select>
                </div>
                <div class="field full">
                    <label>Monthly Salary (₹)</label>
                    <input type="number" name="monthlySalary"
                           value="${employee.monthlySalary}" min="0.01" max="99999999.99"
                           step="0.01" placeholder="Enter monthly salary" required>
                </div>
                <div class="field full">
                    <label>Address</label>
                    <textarea name="address" rows="3" required>${employee.address}</textarea>
                </div>
                <c:if test="${not empty employee}">
                    <div class="field full">
                        <label>Employment Status</label>
                        <select name="status">
                            <option value="Working" ${employee.status == 'Working' ? 'selected' : ''}>Working</option>
                            <option value="Not Working" ${employee.status == 'Not Working' ? 'selected' : ''}>Not Working</option>
                        </select>
                    </div>
                </c:if>
            </div>

            <div class="form-actions">
                <a class="cancel-btn" href="${pageContext.request.contextPath}/employees">Cancel</a>
                <button class="primary-btn" type="submit">
                    ${empty employee ? 'Save Employee' : 'Update Employee'}
                </button>
            </div>
        </form>
    </section>
</div>
</body>
</html>