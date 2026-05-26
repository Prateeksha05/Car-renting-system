package com.carrental.service;

import com.carrental.dao.UserDAO;
import com.carrental.model.User;

public class UserService {

    private final UserDAO userDAO = new UserDAO();

    /**
     * Authenticates a user. Returns User on success, null on failure.
     */
    public User login(String username, String password) {
        if (username == null || username.trim().isEmpty() ||
            password == null || password.trim().isEmpty()) {
            return null;
        }
        return userDAO.login(username.trim(), password);
    }

    /**
     * Registers a new user. Returns a message indicating success or failure.
     */
    public String register(String username, String password, String fullName, String email) {
        if (username == null || username.trim().isEmpty()) return "Username is required.";
        if (password == null || password.length() < 4)    return "Password must be at least 4 characters.";
        if (fullName == null || fullName.trim().isEmpty()) return "Full name is required.";

        if (userDAO.usernameExists(username.trim())) {
            return "Username already taken. Please choose another.";
        }

        User user = new User();
        user.setUsername(username.trim());
        user.setPassword(password);
        user.setFullName(fullName.trim());
        user.setEmail(email != null ? email.trim() : "");

        boolean success = userDAO.register(user);
        return success ? "SUCCESS" : "Registration failed. Please try again.";
    }
}
