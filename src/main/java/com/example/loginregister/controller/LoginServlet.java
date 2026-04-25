package com.example.loginregister.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import com.example.loginregister.service.UserService;
import com.example.loginregister.service.UserServiceImpl;

import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    private UserService userService = new UserServiceImpl();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // 1. Get form parameters
        String user = request.getParameter("username");
        String pass = request.getParameter("password");

        // 2. Call model layer for validation
        if (userService.loginUser(user, pass)) {
            // Login success: store username in request and forward to index.jsp
            request.setAttribute("username", user);
            request.getRequestDispatcher("index.jsp").forward(request, response);
        } else {
            // Login failed: store error message and forward back to login.jsp
            request.setAttribute("errorMsg", "Invalid username or password, please try again!");
            request.getRequestDispatcher("login.jsp").forward(request, response);
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getRequestDispatcher("login.jsp").forward(request, response);
    }
}