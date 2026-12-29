<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>All Students Fee Overview</title>

    <style>
        * { box-sizing:border-box; }
        body { margin:0; background:#f4f6fb; font-family:Arial,sans-serif; color:#202938; }
        .container { max-width:1250px; margin:35px auto; padding:20px; }
        .header { display:flex; justify-content:space-between; align-items:center; flex-wrap:wrap; gap:15px; margin-bottom:25px; }
        h1 { margin:0 0 7px; font-size:27px; }
        .muted { color:#718096; }
        .cards { display:grid; grid-template-columns:repeat(auto-fit,minmax(190px,1fr)); gap:15px; margin-bottom:22px; }
        .card { background:white; padding:22px; border-radius:12px; border:1px solid #e5eaf1; box-shadow:0 3px 12px rgba(0,0,0,.03); }
        .card small { color:#718096; display:block; margin-bottom:10px; }
        .card strong { font-size:25px; }
        .green { background:#effaf4; }
        .orange { background:#fff7ed; }
        .toolbar { display:flex; gap:12px; flex-wrap:wrap; margin-bottom:18px; }
        input,select { padding:12px; border:1px solid #d5dce5; border-radius:8px; font-size:14px; background:white; }
        input { flex:1; min-width:220px; }
        .table-card { background:white; border-radius:12px; padding:20px; border:1px solid #e5eaf1; overflow:hidden; }
        .table-wrap { overflow-x:auto; }
        table { width:100%; border-collapse:collapse; min-width:850px; }
        th,td { padding:15px 12px; text-align:left; border-bottom:1px solid #edf0f4; }
        th { background:#f7f9fc; color:#536176; font-size:13px; }
        td { font-size:14px; }
        .status { padding:6px 11px; border-radius:20px; font-size:12px; font-weight:bold; }
        .paid { background:#e7f8ed; color:#16834b; }
        .partial { background:#fff4dc; color:#a36500; }
        .unpaid { background:#ffebeb; color:#bd3333; }
        .view { color:#3157d5; text-decoration:none; font-weight:bold; }
        .empty { text-align:center; padding:30px; color:#718096; }
        .back { color:#3157d5; text-decoration:none; font-weight:bold; }
        @media print {
            body { background:white; }
            .toolbar,.back { display:none; }
            .container { margin:0; max-width:none; }
            .table-card,.card { box-shadow:none; }
        }
    </style>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/nestora-common.css">
</head>

<body>
<div class="container">

    <a class="nestora-dashboard-nav" href="${pageContext.request.contextPath}/dashboard">← Dashboard</a>
<div class="header">
        <div>
            <h1>All Students Fee Overview</h1>
            <div class="muted">Annual fee collection and pending balance report</div>
        </div>
        <div>
            <strong>Academic Year: <c:out value="${academicYear}"/></strong>
            <p class="muted">Annual Fee Per Student: ₹50,000</p>
            
        </div>
    </div>

    <div class="cards">
        <div class="card">
            <small>Total Living Students</small>
            <strong><c:out value="${totalStudents}"/></strong>
        </div>
        <div class="card">
            <small>Total Expected Fees</small>
            <strong>₹<fmt:formatNumber value="${totalFee}" minFractionDigits="2"/></strong>
        </div>
        <div class="card green">
            <small>Total Collected</small>
            <strong>₹<fmt:formatNumber value="${totalPaid}" minFractionDigits="2"/></strong>
        </div>
        <div class="card orange">
            <small>Total Pending</small>
            <strong>₹<fmt:formatNumber value="${totalPending}" minFractionDigits="2"/></strong>
        </div>
    </div>

    <div class="table-card">
        <h3>Student Fee Details</h3>

        <div class="toolbar">
            <input type="text" id="searchInput"
                   placeholder="Search by student name or mobile number...">

            <select id="statusFilter">
                <option value="all">All Status</option>
                <option value="paid">Paid</option>
                <option value="partial">Partial</option>
                <option value="unpaid">Unpaid</option>
            </select>

            <button onclick="window.print()">Print Report</button>
        </div>

        <div class="table-wrap">
            <table id="feeTable">
                <thead>
                <tr>
                    <th>Student Name</th>
                    <th>Mobile Number</th>
                    <th>Room</th>
                    <th>Annual Fee</th>
                    <th>Paid</th>
                    <th>Pending</th>
                    <th>Status</th>
                    <th>Action</th>
                </tr>
                </thead>
                <tbody>
                <c:forEach var="s" items="${students}">
                    <tr>
                        <td><c:out value="${s.name}"/></td>
                        <td><c:out value="${s.mobileNo}"/></td>
                        <td><c:out value="${s.roomNo}"/></td>
                        <td>₹50,000.00</td>
                        <td>₹<fmt:formatNumber value="${s.totalPaid}" minFractionDigits="2"/></td>
                        <td>₹<fmt:formatNumber value="${s.pending}" minFractionDigits="2"/></td>
                        <td>
                            <c:choose>
                                <c:when test="${s.status eq 'Paid'}">
                                    <span class="status paid">Paid</span>
                                </c:when>
                                <c:when test="${s.status eq 'Partial'}">
                                    <span class="status partial">Partial</span>
                                </c:when>
                                <c:otherwise>
                                    <span class="status unpaid">Unpaid</span>
                                </c:otherwise>
                            </c:choose>
                        </td>
                        <td>
                            <a class="view"
                               href="${pageContext.request.contextPath}/fees?mobileNo=${s.mobileNo}">
                                View Fees
                            </a>
                        </td>
                    </tr>
                </c:forEach>

                <c:if test="${empty students}">
                    <tr><td colspan="8" class="empty">No living students found.</td></tr>
                </c:if>
                </tbody>
            </table>
        </div>

        <p class="muted" id="noResults" style="display:none;text-align:center;padding:20px;">
            No matching students found.
        </p>
    </div>
</div>

<script>
    const searchInput = document.getElementById("searchInput");
    const statusFilter = document.getElementById("statusFilter");

    function filterStudents() {
        const search = searchInput.value.toLowerCase();
        const status = statusFilter.value;
        const rows = document.querySelectorAll("#feeTable tbody tr");
        let visible = 0;

        rows.forEach(row => {
            if (row.cells.length < 8) return;

            const text = row.cells[0].textContent.toLowerCase() + " " +
                         row.cells[1].textContent.toLowerCase();
            const rowStatus = row.cells[6].textContent.trim().toLowerCase();

            const matchesSearch = text.includes(search);
            const matchesStatus = status === "all" || rowStatus === status;

            row.style.display = matchesSearch && matchesStatus ? "" : "none";

            if (matchesSearch && matchesStatus) visible++;
        });

        document.getElementById("noResults").style.display =
            visible === 0 ? "block" : "none";
    }

    searchInput.addEventListener("input", filterStudents);
    statusFilter.addEventListener("change", filterStudents);
</script>

</body>
</html>