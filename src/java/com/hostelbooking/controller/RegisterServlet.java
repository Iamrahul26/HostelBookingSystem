package com.hostelbooking.controller;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.IOException;
import com.hostelbooking.dao.UserDAO;
import com.hostelbooking.model.User;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        User u = new User();
        u.setName(name);
        u.setEmail(email);
        u.setPassword(password);
        u.setRole("student");

        UserDAO dao = new UserDAO();
        boolean result = dao.registerUser(u);

        if (result)
            response.sendRedirect("login.jsp?msg=success");
        else
            response.sendRedirect("register.jsp?msg=error");
    }
}
