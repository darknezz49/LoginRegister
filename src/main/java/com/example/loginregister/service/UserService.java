package com.example.loginregister.service;

public interface UserService {
    boolean loginUser(String username, String password);
    boolean registerUser(String username, String password, String confirmPassword);
}