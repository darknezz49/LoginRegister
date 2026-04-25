package com.example.loginregister.service;

public class UserServiceImpl implements UserService {

    @Override
    public boolean loginUser(String username, String password) {
        // Hardcoded mock login: username is admin, password is 123456
        return "admin".equals(username) && "123456".equals(password);
    }

    @Override
    public boolean registerUser(String username, String password, String confirmPassword) {
        // Validate username is not empty
        if (username == null || username.trim().isEmpty()) {
            return false;
        }
        // Validate password length is greater than 6 characters
        if (password == null || password.length() <= 6) {
            return false;
        }
        // Validate both passwords match
        return password.equals(confirmPassword);
    }
}