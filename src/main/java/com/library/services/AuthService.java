package com.library.services;

import com.library.dao.UserDAO;
import com.library.models.User;

public class AuthService {
    private UserDAO userDAO;
    
    public AuthService() {
        this.userDAO = new UserDAO();
    }
    
    public boolean authenticate(String username, String password) {
        if (username == null || username.trim().isEmpty()) {
            throw new IllegalArgumentException("Username is required");
        }
        if (password == null || password.trim().isEmpty()) {
            throw new IllegalArgumentException("Password is required");
        }
        return userDAO.authenticate(username, password);
    }
    
    public User getUser(String username) {
        return userDAO.findByUsername(username);
    }
}