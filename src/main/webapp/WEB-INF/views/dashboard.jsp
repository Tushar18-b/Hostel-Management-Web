<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>HMS | Admin Dashboard</title>
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/dashboard.css">
<link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.7.2/css/all.min.css">
</head>
<body>

<div class="sidebar">
    <div class="brand"><span class="nestora-brand-text">NESTORA</span></div>

    <p class="menu-title">MAIN MENU</p>

    <a href="${pageContext.request.contextPath}/dashboard" class="active">Dashboard</a>
    <a href="${pageContext.request.contextPath}/students">Students</a>
    <a href="${pageContext.request.contextPath}/attendance">Daily Attendance</a>
<a href="${pageContext.request.contextPath}/rooms">Rooms</a>
    <a href="${pageContext.request.contextPath}/fees">Fees & Payments</a>
    <a href="${pageContext.request.contextPath}/fee-overview">Fee Overview</a>
    <a href="${pageContext.request.contextPath}/employees">Employee Management</a>

    <div class="sidebar-bottom">
        <a href="${pageContext.request.contextPath}/settings">Settings</a>
        <a href="${pageContext.request.contextPath}/logout">Logout</a>
    </div>
</div>

<div class="main-content">

    <header>
        <div>
            <h1>Dashboard Overview</h1>
            <p>Welcome back, Tushar! Here's what's happening today.</p>
        </div>

        <div class="admin-profile">
            <div class="avatar">A</div>
            <div>
                <strong>Administrator</strong>
                <small>Super Admin</small>
            </div>
        </div>
    </header>

    <section class="welcome">
        <div>
            <span>HOSTEL MANAGEMENT SYSTEM</span>
            <h2>Manage your hostel smarter.</h2>
            <p>Monitor students, rooms, payments and employees from one place.</p>
        </div>
        <div class="welcome-icon"><i class="fa-solid fa-building"></i></div>
    </section>

    <h2 class="section-heading">Quick Overview</h2>

    <section class="stats">

        <div class="stat-card">
            <div class="stat-icon purple"><i class="fa-solid fa-user-graduate"></i></div>
            <p>Total Students</p>
            <h2>${totalStudents}</h2>
            <small>Student records</small>
        </div>

        <div class="stat-card">
            <div class="stat-icon blue"><i class="fa-solid fa-bed"></i></div>
            <p>Total Rooms</p>
            <h2>${totalRooms}</h2>
            <small>Room management</small>
        </div>

        <div class="stat-card">
            <div class="stat-icon orange"><i class="fa-solid fa-briefcase"></i></div>
            <p>Total Employees</p>
            <h2>${totalEmployees}</h2>
            <small>Employee records</small>
        </div>

        <div class="stat-card">
            <div class="stat-icon green"><i class="fa-solid fa-credit-card"></i></div>
            <p>Fee Collected</p>
            <h2>${totalFeeCollected}</h2>
            <small>Pending: ${totalFeePending}</small>
            <small>Collection: ${feeCollectionPercentage}%</small>
            <small>Academic Year: ${academicYear}</small>
        </div>

    </section>

    <h2 class="section-heading">Management Modules</h2>

    <section class="modules">

        <div class="module-card">
            <span><i class="fa-solid fa-user-graduate"></i></span>
            <h3>Student Management</h3>
            <p>Add, update and manage student information.</p>
            <a href="${pageContext.request.contextPath}/students">Explore &rarr;</a>
        </div>

        <div class="module-card">
            <span><i class="fa-solid fa-clipboard-check"></i></span>
            <h3>Daily Attendance</h3>
            <p>Mark daily attendance and review student percentages.</p>
            <a href="${pageContext.request.contextPath}/attendance">Explore &rarr;</a>
        </div>

        <div class="module-card">
            <span><i class="fa-solid fa-bed"></i></span>
            <h3>Room Management</h3>
            <p>Manage room availability and allocation.</p>
            <a href="${pageContext.request.contextPath}/rooms">Explore &rarr;</a>
        </div>

        <div class="module-card">
            <span><i class="fa-solid fa-money-bill-wave"></i></span>
            <h3>Fee Management</h3>
            <p>Track student fees and payment details.</p>
            <a href="${pageContext.request.contextPath}/fees">Explore &rarr;</a>
        </div>

        <div class="module-card">
            <span><i class="fa-solid fa-briefcase"></i></span>
            <h3>Employee Management</h3>
            <p>Manage hostel staff and employee records.</p>
            <a href="${pageContext.request.contextPath}/employees">Explore &rarr;</a>
        </div>

    </section>

    <footer>
        &copy; 2026 Nestora. All rights reserved.
    </footer>

</div>

</body>
</html>
