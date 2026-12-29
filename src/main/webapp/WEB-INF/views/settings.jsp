<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.Map" %>

<%
    Map<String, String> settings =
        (Map<String, String>) request.getAttribute("settings");

    if (settings == null) {
        settings = new java.util.HashMap<>();
    }

    String hostelName = settings.getOrDefault("hostelName", "");
    String address = settings.getOrDefault("address", "");
    String contact = settings.getOrDefault("contact", "");
    String email = settings.getOrDefault("email", "");
    String annualFee = settings.getOrDefault("annualFee", "50000");
    String academicYear = settings.getOrDefault("academicYear", "2026-2027");
%>

<!DOCTYPE html>
<html>
<head>
    <title>Settings | Hostel Management</title>

    <style>
        * { box-sizing: border-box; }

        body {
            margin: 0;
            padding: 30px;
            font-family: Arial, sans-serif;
            background: #f5f6fc;
            color: #263247;
        }

        .container {
            max-width: 1000px;
            margin: auto;
        }

        .header {
            display: flex;
            justify-content: space-between;
            align-items: center;
            margin-bottom: 25px;
            gap: 15px;
        }

        h1 { margin: 0 0 8px; }

        .subtitle { color: #7b8495; }

        .back {
            color: #4059c9;
            text-decoration: none;
            font-weight: bold;
        }

        .card {
            background: white;
            padding: 28px;
            border-radius: 12px;
            margin-bottom: 22px;
            box-shadow: 0 3px 12px rgba(0,0,0,.04);
        }

        h2 {
            font-size: 20px;
            margin: 0 0 8px;
        }

        .description {
            color: #7b8495;
            margin-bottom: 24px;
            font-size: 14px;
        }

        .grid {
            display: grid;
            grid-template-columns: 1fr 1fr;
            gap: 20px;
        }

        .field { margin-bottom: 18px; }

        label {
            display: block;
            font-weight: bold;
            margin-bottom: 8px;
            font-size: 14px;
        }

        input, textarea, select {
            width: 100%;
            height: 46px;
            padding: 12px 14px;
            border: 1px solid #dce1ea;
            border-radius: 8px;
            font-size: 14px;
            outline: none;
            background-color: #fff;
            color: #263247;
            font-family: Arial, sans-serif;
        }

        select {
            cursor: pointer;
            appearance: none;
            padding-right: 38px;
            background-image: url("data:image/svg+xml,%3Csvg xmlns='http://www.w3.org/2000/svg' width='16' height='16' viewBox='0 0 24 24' fill='none' stroke='%236b7280' stroke-width='2' stroke-linecap='round' stroke-linejoin='round'%3E%3Cpath d='m6 9 6 6 6-6'/%3E%3C/svg%3E");
            background-repeat: no-repeat;
            background-position: right 14px center;
        }

        input:focus, textarea:focus, select:focus {
            border-color: #4059c9;
            box-shadow: 0 0 0 3px rgba(64,89,201,.10);
        }

        input:focus, textarea:focus {
            border-color: #4059c9;
        }

        textarea {
            resize: vertical;
            min-height: 85px;
        }

        .actions {
            display: flex;
            justify-content: flex-end;
            margin-top: 22px;
        }

        button {
            border: none;
            background: #4059c9;
            color: white;
            padding: 13px 25px;
            border-radius: 7px;
            font-weight: bold;
            cursor: pointer;
        }

        .success {
            background: #e7f7ed;
            color: #187443;
            padding: 13px;
            border-radius: 7px;
            margin-bottom: 20px;
        }

        @media(max-width: 650px) {
            body { padding: 15px; }
            .grid { grid-template-columns: 1fr; gap: 0; }
            .header { align-items: flex-start; }
        }
    </style>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/nestora-common.css">
</head>

<body>

<div class="container">

    <a class="nestora-dashboard-nav" href="${pageContext.request.contextPath}/dashboard">← Dashboard</a>
<div class="header">
        <div>
            <h1>Settings</h1>
            <div class="subtitle">
                Manage your hostel information and system preferences.
            </div>
        </div>

        
    </div>

    <% if ("true".equals(request.getParameter("success"))) { %>
        <div class="success">
            Settings saved successfully!
        </div>
    <% } %>

    <% if ("true".equals(request.getParameter("passwordSuccess"))) { %>
        <div class="success">Password changed successfully!</div>
    <% } %>

    <% if (request.getParameter("passwordError") != null) {
        String error = request.getParameter("passwordError");
        String message = "Unable to change password.";
        if ("empty".equals(error)) message = "Please fill in all password fields.";
        else if ("length".equals(error)) message = "New password must be 8 to 64 characters.";
        else if ("mismatch".equals(error)) message = "New password and confirmation do not match.";
        else if ("same".equals(error)) message = "New password must be different from current password.";
        else if ("incorrect".equals(error)) message = "Current password is incorrect.";
    %>
        <div style="background:#fdecec;color:#b42318;padding:13px;border-radius:7px;margin-bottom:20px;">
            <%= message %>
        </div>
    <% } %>
    <form method="post"
          action="<%= request.getContextPath() %>/settings">

        <div class="card">
            <h2>Hostel Information</h2>
            <div class="description">
                Update your hostel's basic contact information.
            </div>

            <div class="field">
                <label>Hostel Name</label>
                <input type="text" name="hostelName"
                       value="<%= hostelName %>"
                       maxlength="150" required>
            </div>

            <div class="field">
                <label>Address</label>
                <textarea name="address"
                          maxlength="1000"><%= address %></textarea>
            </div>

            <div class="grid">
                <div class="field">
                    <label>Contact Number</label>
                    <input type="text" name="contact"
                           value="<%= contact %>" maxlength="20">
                </div>

                <div class="field">
                    <label>Email Address</label>
                    <input type="email" name="email"
                           value="<%= email %>" maxlength="150">
                </div>
            </div>
        </div>

        <div class="card">
            <h2>Fee Settings</h2>
            <div class="description">
                Configure annual student fees and academic session.
            </div>

            <div class="grid">
                <div class="field">
                    <label>Annual Student Fee (₹)</label>
                    <input type="number" name="annualFee"
                           value="<%= annualFee %>"
                           min="0.01" max="99999999.99"
                           step="0.01" required>
                </div>

                <div class="field">
                    <label>Academic Year</label>
                    <select name="academicYear" required>
                        <% for (int year = 2024; year <= 2030; year++) {
                            String optionYear = year + "-" + (year + 1);
                        %>
                            <option value="<%= optionYear %>"
                                <%= optionYear.equals(academicYear) ? "selected" : "" %>>
                                <%= optionYear %>
                            </option>
                        <% } %>
                    </select>
                </div>
            </div>
        <div class="actions">
            <button type="submit">Save Settings</button>
        </div>
        </div>

    </form>

    <div class="card">
        <h2>Account Security</h2>
        <div class="description">
            Change your administrator account password.
        </div>

        <form method="post"
              action="<%= request.getContextPath() %>/change-password">

            <div class="field">
                <label>Current Password</label>
                <input type="password" name="currentPassword"
                       autocomplete="current-password"
                       required>
            </div>

            <div class="field">
                <label>New Password</label>
                <input type="password" name="newPassword"
                       minlength="8" maxlength="64"
                       autocomplete="new-password"
                       required>
            </div>

            <div class="field">
                <label>Confirm New Password</label>
                <input type="password" name="confirmPassword"
                       minlength="8" maxlength="64"
                       autocomplete="new-password"
                       required>
            </div>

            <div class="actions">
                <button type="submit">Change Password</button>
            </div>
        </form>
    </div>
</div>

</body>
</html>