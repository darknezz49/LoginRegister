package com.example.loginregister.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import com.example.loginregister.service.UserService;
import com.example.loginregister.service.UserServiceImpl;

import java.io.IOException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    private UserService userService = new UserServiceImpl();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // 1. Get form parameters
        String user = request.getParameter("username");
        String pass = request.getParameter("password");
        String confirm = request.getParameter("confirmPassword");

        // 2. Call model layer for validation
        if (userService.registerUser(user, pass, confirm)) {
            // Registration success: set success message and forward to login.jsp
            request.setAttribute("successMsg", "Registration successful, please login!");
            request.getRequestDispatcher("login.jsp").forward(request, response);
        } else {
            // Registration failed: store error message and forward back to register.jsp
            request.setAttribute("errorMsg", "Registration failed: username is empty, password less than 7 digits, or passwords do not match!");
            request.getRequestDispatcher("register.jsp").forward(request, response);
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getRequestDispatcher("register.jsp").forward(request, response);
    }
}