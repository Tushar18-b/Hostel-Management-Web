
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>HMS | Admin Portal</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">
</head>

<body>

<div class="page-wrapper">

    <div class="login-card">

        <!-- LEFT VISUAL SECTION -->
        <section class="visual-section">

            <div class="glow glow-one"></div>
            <div class="glow glow-two"></div>

            <div class="brand">
                <div class="brand-icon">N</div>
                <span>NEST<span class="brand-light">ORA</span></span>
            </div>

            <div class="visual-content">

                <span class="eyebrow">
                    <span class="live-dot"></span>
                    SMART HOSTEL MANAGEMENT
                </span>

                <h1>
                    Your Hostel.<br>
                    <span>One Platform.</span>
                </h1>

                <p>
                    Manage students, rooms, employees and
                    payments through one seamless platform.
                </p>

                <div class="visual-art">
                    <div class="art-orbit orbit-one"></div>
                    <div class="art-orbit orbit-two"></div>

                    <div class="building">
                        <div class="building-roof"></div>
                        <div class="building-body">
                            <div class="building-windows">
                                <i></i><i></i><i></i>
                                <i></i><i></i><i></i>
                                <i></i><i></i><i></i>
                            </div>
                            <div class="building-door"></div>
                        </div>
                    </div>

                    <div class="art-label">
                        <span>✦</span> Smart Living, Simplified
                    </div>
                </div>

            </div>

            <div class="visual-footer">
                <span>MANAGEMENT MADE SIMPLE</span>
                <span>EST. FOR MODERN HOSTELS</span>
            </div>

        </section>

        <!-- RIGHT LOGIN SECTION -->
        <section class="form-section">

            <div class="form-top">
                <span class="secure-badge">
                    <span>✦</span> SECURE ADMIN ACCESS
                </span>
            </div>

            <div class="form-content">

                <div class="welcome-icon">✧</div>

                <h2>Welcome back!</h2>

                <p class="subtitle">
                    Sign in to access your management dashboard.
                </p>

                <form action="${pageContext.request.contextPath}/login"
                      method="post">

                    <div class="input-group">
                        <label for="username">USERNAME</label>

                        <input type="text"
                               id="username"
                               name="username"
                               placeholder="Enter your username"
                               autocomplete="username"
                               required>
                    </div>

                    <div class="input-group">
                        <label for="password">PASSWORD</label>

                        <input type="password"
                               id="password"
                               name="password"
                               placeholder="Enter your password"
                               autocomplete="current-password"
                               required>
                    </div>

                    <% if (request.getAttribute("error") != null) { %>
                        <div class="error-message">
                            <%= request.getAttribute("error") %>
                        </div>
                    <% } %>

                    <button type="submit" class="login-button">
                        <span>Sign In to Dashboard</span>
                        <span class="button-arrow">→</span>
                    </button>

                </form>

                <div class="form-note">
                    <span>🔒</span>
                    Your account is protected with secure access.
                </div>

            </div>

            <div class="form-footer">
                <span>NESTORA ADMIN PORTAL</span>
                <span>© 2026 ALL RIGHTS RESERVED</span>
            </div>

        </section>

    </div>

</div>

</body>
</html>
