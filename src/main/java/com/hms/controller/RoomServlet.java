package com.hms.controller;

import com.hms.dao.RoomDAO;
import com.hms.model.Room;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/rooms")
public class RoomServlet extends HttpServlet {

    private final RoomDAO dao = new RoomDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setAttribute("rooms", dao.getAllRooms());
        request.setAttribute("totalRooms", dao.getTotalRooms());
        request.setAttribute("availableRooms", dao.getAvailableRooms());
        request.setAttribute("bookedRooms", dao.getBookedRooms());

        request.getRequestDispatcher("/WEB-INF/views/rooms.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String action = request.getParameter("action");
        String number = request.getParameter("number");

        boolean success = false;
        String message;

        if ("add".equals(action)) {
            if (number == null || !number.trim().matches("[A-Za-z0-9-]{1,10}")) {
                message = "Enter a valid room number.";
            } else if (dao.getRoomByNumber(number.trim()) != null) {
                message = "This room number already exists.";
            } else {
                String activate = "Yes".equals(request.getParameter("activate")) ? "Yes" : "NO";
                success = dao.addRoom(new Room(number.trim(), activate, "Not Booked"));
                message = success ? "Room added successfully." : "Unable to add room.";
            }

        } else if ("update".equals(action)) {
            if (number == null || number.trim().isEmpty()) {
                message = "Room number is required.";
            } else {
                Room room = dao.getRoomByNumber(number.trim());

                if (room == null) {
                    message = "Room not found.";
                } else if ("Booked".equals(room.getRoomStatus())
                        && "NO".equals(request.getParameter("activate"))) {
                    message = "A booked room cannot be deactivated.";
                } else {
                    room.setActivate("Yes".equals(request.getParameter("activate")) ? "Yes" : "NO");
                    success = dao.updateRoom(room);
                    message = success ? "Room updated successfully." : "Unable to update room.";
                }
            }

        } else if ("delete".equals(action)) {
            success = dao.deleteRoom(number);
            message = success
                    ? "Room deleted successfully."
                    : "Room could not be deleted. It may be booked or not exist.";

        } else {
            message = "Invalid operation.";
        }

        request.getSession().setAttribute("roomMessage", message);
        response.sendRedirect(request.getContextPath() + "/rooms");
    }
}
