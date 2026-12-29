<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Room Management | Hostel Management</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/rooms.css">
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/nestora-common.css">
</head>
<body>
<div class="page">

    <a class="nestora-dashboard-nav" href="${pageContext.request.contextPath}/dashboard">← Dashboard</a>
<header class="topbar">
        <div>
            <p class="eyebrow">HOSTEL MANAGEMENT SYSTEM</p>
            <h1>Room Management</h1>
            <p class="subtitle">Manage rooms, availability and activation status.</p>
        </div>
        
    </header>

    <c:if test="${not empty sessionScope.roomMessage}">
        <div class="notice">
            <c:out value="${sessionScope.roomMessage}"/>
        </div>
        <c:remove var="roomMessage" scope="session"/>
    </c:if>

    <section class="stats">
        <div class="stat-card">
            <span>Total Rooms</span>
            <strong>${totalRooms}</strong>
        </div>
        <div class="stat-card">
            <span>Available Rooms</span>
            <strong>${availableRooms}</strong>
        </div>
        <div class="stat-card">
            <span>Booked Rooms</span>
            <strong>${bookedRooms}</strong>
        </div>
    </section>

    <section class="panel">
        <div class="section-heading">
            <div>
                <h2>Add New Room</h2>
                <p>Create a room and set its activation status.</p>
            </div>
        </div>

        <form method="post" action="${pageContext.request.contextPath}/rooms" class="add-form">
            <input type="hidden" name="action" value="add">

            <div class="field">
                <label for="number">Room Number</label>
                <input id="number" name="number" type="text" maxlength="10"
                       placeholder="e.g. 101" required>
            </div>

            <div class="field">
                <label for="addActivate">Room Activation</label>
                <select id="addActivate" name="activate">
                    <option value="Yes">Active</option>
                    <option value="NO">Inactive</option>
                </select>
            </div>

            <button class="primary-btn" type="submit">Add Room</button>
        </form>
    </section>

    <section class="panel">
        <div class="section-heading">
            <div>
                <h2>All Rooms</h2>
                <p>View and manage existing rooms.</p>
            </div>
            <span class="count">${rooms.size()} Rooms</span>
        </div>

        <div class="table-wrap">
            <table>
                <thead>
                <tr>
                    <th>Room Number</th>
                    <th>Activation</th>
                    <th>Occupancy</th>
                    <th>Update Activation</th>
                    <th>Actions</th>
                </tr>
                </thead>
                <tbody>
                <c:forEach var="room" items="${rooms}">
                    <tr>
                        <td><strong><c:out value="${room.number}"/></strong></td>
                        <td>
                            <span class="${room.activate eq 'Yes' ? 'status-active' : 'status-inactive'}">
                                <c:out value="${room.activate}"/>
                            </span>
                        </td>
                        <td>
                            <span class="${room.occupancy ge room.capacity ? 'status-booked' : 'status-available'}">
                                ${room.occupancyLabel} occupied
                            </span>
                        </td>
                        <td>
                            <form method="post" action="${pageContext.request.contextPath}/rooms" class="inline-form">
                                <input type="hidden" name="action" value="update">
                                <input type="hidden" name="number" value="<c:out value='${room.number}'/>">
                                <select name="activate">
                                    <option value="Yes" ${room.activate eq 'Yes' ? 'selected' : ''}>Active</option>
                                    <option value="NO" ${room.activate eq 'NO' ? 'selected' : ''}>Inactive</option>
                                </select>
                                <button class="small-btn" type="submit">Save</button>
                            </form>
                        </td>
                        <td>
                            <form method="post" action="${pageContext.request.contextPath}/rooms"
                                  onsubmit="return confirm('Delete this room?');">
                                <input type="hidden" name="action" value="delete">
                                <input type="hidden" name="number" value="<c:out value='${room.number}'/>">
                                <button class="delete-btn" type="submit">Delete</button>
                            </form>
                        </td>
                    </tr>
                </c:forEach>

                <c:if test="${empty rooms}">
                    <tr>
                        <td colspan="5" class="empty">No rooms found.</td>
                    </tr>
                </c:if>
                </tbody>
            </table>
        </div>
    </section>
</div>
</body>
</html>
