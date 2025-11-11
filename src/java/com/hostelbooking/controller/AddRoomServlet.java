package com.hostelbooking.controller;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.IOException;
import java.sql.*;
import com.hostelbooking.dao.DBConnection;

@WebServlet("/addRoom")
public class AddRoomServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String room_number = request.getParameter("room_number");
        String type = request.getParameter("type");
        int capacity = Integer.parseInt(request.getParameter("capacity"));
        double price = Double.parseDouble(request.getParameter("price"));

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO rooms(room_number, type, capacity, price) VALUES (?, ?, ?, ?)");
            ps.setString(1, room_number);
            ps.setString(2, type);
            ps.setInt(3, capacity);
            ps.setDouble(4, price);
            ps.executeUpdate();
            response.sendRedirect("adminDashboard.jsp?msg=room_added");
        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Error: " + e.getMessage());
        }
    }
}
