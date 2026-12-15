package com.ecommerce.services;

import com.ecommerce.base.BaseService;
import com.ecommerce.models.User;
import java.util.ArrayList;
import java.util.List;

public class LoginService extends BaseService {
    // Encapsulated list of users
    private final List<User> registeredUsers = new ArrayList<>();
    private boolean loggedIn = false;

    public LoginService() {
        registeredUsers.add(new User("Test User", "user@ecommerce.com", "Pass@123"));
    }

    @Override
    public String getModuleName() {
        return "Login Module";
    }

    public String login(String email, String password) {
        if (isNullOrEmpty(email) || isNullOrEmpty(password)) {
            loggedIn = false;
            return "Email and password are required";
        }

        // Loop through registered users to validate credentials
        for (User user : registeredUsers) {
            if (user.getEmail().equals(email)) {
                if (user.getPassword().equals(password)) {
                    loggedIn = true;
                    return "Login successful";
                } else {
                    loggedIn = false;
                    return "Invalid password";
                }
            }
        }

        loggedIn = false;
        return "User not registered";
    }

    public boolean isLoggedIn() {
        return loggedIn;
    }
}
