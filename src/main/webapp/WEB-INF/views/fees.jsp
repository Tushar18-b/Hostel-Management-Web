<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Annual Fee Management | Hostel Management</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/fees.css">

    <style>
        .annual-page { max-width: 1150px; margin: 25px auto; padding: 20px; color: #202938; }
        .annual-header { display:flex; justify-content:space-between; align-items:center; flex-wrap:wrap; gap:15px; margin-bottom:25px; }
        .annual-header h1 { margin:0; font-size:27px; }
        .annual-header p { color:#718096; margin:7px 0 0; }
        .annual-card { background:#fff; border:1px solid #e5eaf1; border-radius:13px; padding:22px; margin-bottom:22px; box-shadow:0 3px 12px rgba(0,0,0,.035); }
        .annual-search { display:flex; gap:12px; flex-wrap:wrap; }
        .annual-search input, .annual-form input { padding:12px 14px; border:1px solid #d5dce5; border-radius:8px; font-size:15px; }
        .annual-search input { flex:1; min-width:220px; }
        .annual-btn { border:0; border-radius:8px; padding:12px 20px; background:#3157d5; color:white; cursor:pointer; font-weight:600; }
        .annual-btn:hover { background:#2445b7; }
        .annual-grid { display:grid; grid-template-columns:repeat(auto-fit,minmax(190px,1fr)); gap:15px; margin:20px 0; }
        .annual-stat { padding:20px; border-radius:12px; background:#f7f9fc; border:1px solid #e7ebf2; }
        .annual-stat small { color:#64748b; display:block; margin-bottom:10px; }
        .annual-stat strong { font-size:25px; }
        .annual-stat.paid { background:#effaf4; }
        .annual-stat.pending { background:#fff7ed; }
        .annual-student { display:grid; grid-template-columns:repeat(auto-fit,minmax(200px,1fr)); gap:15px; }
        .annual-student span { display:block; color:#718096; font-size:13px; margin-bottom:5px; }
        .annual-progress { height:10px; border-radius:20px; background:#e8edf4; overflow:hidden; margin-top:12px; }
        .annual-progress div { height:100%; background:#16a36a; }
        .annual-form { display:flex; gap:12px; flex-wrap:wrap; align-items:end; }
        .annual-form .field { display:flex; flex-direction:column; gap:7px; flex:1; min-width:200px; }
        .annual-form label { font-size:14px; font-weight:600; }
        .annual-table-wrap { overflow-x:auto; }
        .annual-table { width:100%; border-collapse:collapse; min-width:650px; }
        .annual-table th, .annual-table td { padding:14px 12px; text-align:left; border-bottom:1px solid #edf0f4; }
        .annual-table th { background:#f7f9fc; color:#536176; font-size:13px; }
        .annual-table td { font-size:14px; }
        .annual-receipt { border:2px dashed #b9c5d5; background:#fbfcfe; }
        .annual-receipt-head { display:flex; justify-content:space-between; flex-wrap:wrap; gap:10px; }
        .annual-alert { padding:13px 16px; border-radius:8px; margin-bottom:18px; }
        .annual-error { background:#fff0f0; color:#b42318; }
        .annual-success { background:#eaf8ef; color:#187443; }
        .annual-muted { color:#718096; }
        .annual-link { color:#3157d5; text-decoration:none; font-weight:600; }
        .annual-print { background:#168653; }
        @media print {
            body * { visibility:hidden !important; }
            #annualReceipt, #annualReceipt * { visibility:visible !important; }
            #annualReceipt { position:absolute; left:0; top:0; width:100%; border:0; box-shadow:none; }
            .no-print { display:none !important; }
        }
    
.receipt-logo {
    display: block;
    width: 150px;
    height: auto;
    object-fit: contain;
    margin-bottom: 12px;
}

</style>

<link rel="stylesheet" href="${pageContext.request.contextPath}/css/nestora-common.css">
</head>

<body>

<div class="annual-page">

    <a class="nestora-dashboard-nav" href="${pageContext.request.contextPath}/dashboard">← Dashboard</a>
<div class="annual-header">
        <div>
            <h1>Annual Fee Management</h1>
            <p>Manage student annual fees and installment payments.</p>
        </div>
        <div>
            <strong>Academic Year: <c:out value="${academicYear}"/></strong>
            <p class="annual-muted">Annual Hostel Fee: ₹50,000</p>
        </div>
    </div>

    <c:if test="${not empty error}">
        <div class="annual-alert annual-error">
            <c:out value="${error}"/>
        </div>
    </c:if>

    <c:if test="${param.success eq '1'}">
        <div class="annual-alert annual-success">
            Payment recorded successfully!
        </div>
    </c:if>

    <div class="annual-card no-print">
        <h3>Search Student</h3>
        <form action="${pageContext.request.contextPath}/fees"
              method="get" class="annual-search">
            <input type="text" name="mobileNo"
                   placeholder="Enter 10-digit student mobile number"
                   maxlength="10" pattern="[0-9]{10}"
                   value="<c:out value='${param.mobileNo}'/>" required>
            <button type="submit" class="annual-btn">Search Student</button>
        </form>
    </div>

    <c:if test="${not empty student}">

        <div class="annual-card">
            <h3>Student Information</h3>
            <div class="annual-student">
                <div><span>Student Name</span><strong><c:out value="${student.studentName}"/></strong></div>
                <div><span>Mobile Number</span><strong><c:out value="${student.mobileNo}"/></strong></div>
                <div><span>Email</span><strong><c:out value="${student.email}"/></strong></div>
                <div><span>Room Number</span><strong><c:out value="${student.roomNo}"/></strong></div>
            </div>
        </div>

        <div class="annual-grid">
            <div class="annual-stat">
                <small>Total Annual Fee</small>
                <strong>₹50,000</strong>
            </div>
            <div class="annual-stat paid">
                <small>Total Amount Paid</small>
                <strong>₹<fmt:formatNumber value="${totalPaid}" minFractionDigits="2" maxFractionDigits="2"/></strong>
            </div>
            <div class="annual-stat pending">
                <small>Pending Balance</small>
                <strong>₹<fmt:formatNumber value="${pending}" minFractionDigits="2" maxFractionDigits="2"/></strong>
            </div>
        </div>

        <div class="annual-card">
            <h3>Fee Payment Progress</h3>
            <c:set var="percentage" value="${totalPaid * 100 / annualFee}"/>
            <strong><fmt:formatNumber value="${percentage}" maxFractionDigits="1"/>% Paid</strong>
            <div class="annual-progress">
                <div style="width:<fmt:formatNumber value='${percentage}' maxFractionDigits='2'/>%"></div>
            </div>
        </div>

        <div class="annual-card no-print">
            <h3>Pay Annual Fee Installment</h3>
            <p class="annual-muted">
                You can pay the annual fee in multiple installments.
                Maximum payable now: ₹<fmt:formatNumber value="${pending}" minFractionDigits="2" maxFractionDigits="2"/>
            </p>

            <c:choose>
                <c:when test="${pending gt 0}">
                    <form action="${pageContext.request.contextPath}/fees"
                          method="post" class="annual-form">

                        <input type="hidden" name="mobileNo"
                               value="<c:out value='${student.mobileNo}'/>">

                        <div class="field">
                            <label>Installment Amount (₹)</label>
                            <input type="number" name="amount" min="0.01"
                                   max="${pending}" step="0.01"
                                   placeholder="Enter amount"
                                   value="<c:out value='${enteredAmount}'/>" required>
                        </div>

                        <button type="submit" class="annual-btn">
                            Record Payment
                        </button>
                    </form>
                </c:when>
                <c:otherwise>
                    <div class="annual-alert annual-success">
                        Annual fee fully paid for this academic year!
                    </div>
                </c:otherwise>
            </c:choose>
        </div>

        <div class="annual-card">
            <h3>Payment History — <c:out value="${academicYear}"/></h3>

            <div class="annual-table-wrap">
                <table class="annual-table">
                    <thead>
                    <tr>
                        <th>Receipt Number</th>
                        <th>Payment Date</th>
                        <th>Amount</th>
                        <th>Action</th>
                    </tr>
                    </thead>
                    <tbody>
                    <c:choose>
                        <c:when test="${not empty payments}">
                            <c:forEach var="payment" items="${payments}">
                                <tr>
                                    <td><c:out value="${payment.receiptNo}"/></td>
                                    <td><fmt:formatDate value="${payment.paymentDate}" pattern="dd-MM-yyyy HH:mm"/></td>
                                    <td>₹<fmt:formatNumber value="${payment.amount}" minFractionDigits="2" maxFractionDigits="2"/></td>
                                    <td>
                                        <a class="annual-link"
                                           href="${pageContext.request.contextPath}/fees?mobileNo=${student.mobileNo}&receiptNo=${payment.receiptNo}">
                                            View Receipt
                                        </a>
                                    </td>
                                </tr>
                            </c:forEach>
                        </c:when>
                        <c:otherwise>
                            <tr>
                                <td colspan="4" style="text-align:center">
                                    No payments recorded for this academic year.
                                </td>
                            </tr>
                        </c:otherwise>
                    </c:choose>
                    </tbody>
                </table>
            </div>
        </div>

        <c:if test="${not empty receipt}">
            <div class="annual-card annual-receipt" id="annualReceipt">
                <div class="annual-receipt-head">
                    <div>
                        <img class="receipt-logo" src="${pageContext.request.contextPath}/images/Nestora%20Hostel%20Management%20Logo.png" alt="Nestora Logo"><h2>HOSTEL FEE RECEIPT</h2>
                        <p class="annual-muted">Annual Fee Payment Confirmation</p>
                    </div>
                    <div><strong>Receipt: <c:out value="${receipt.receiptNo}"/></strong></div>
                </div>

                <hr>

                <p><strong>Student Name:</strong> <c:out value="${student.studentName}"/></p>
                <p><strong>Mobile Number:</strong> <c:out value="${receipt.mobileNo}"/></p>
                <p><strong>Room Number:</strong> <c:out value="${student.roomNo}"/></p>
                <p><strong>Academic Year:</strong> <c:out value="${receipt.academicYear}"/></p>
                <p><strong>Payment Date:</strong>
                    <fmt:formatDate value="${receipt.paymentDate}" pattern="dd-MM-yyyy HH:mm:ss"/>
                </p>
                <h3>Amount Received: ₹<fmt:formatNumber value="${receipt.amount}" minFractionDigits="2" maxFractionDigits="2"/></h3>
                <p class="annual-muted">This receipt confirms the installment payment recorded in the hostel management system.</p>

                <div class="no-print">
                    <button class="annual-btn annual-print" onclick="window.print()">
                        Print / Save Receipt
                    </button>
                </div>
            </div>
        </c:if>

    </c:if>

</div>

</body>
</html>