package com.ecommerce.services;

import com.ecommerce.base.BaseService;
import com.ecommerce.models.User;
import java.util.ArrayList;
import java.util.List;

public class RegistrationService extends BaseService {
    // Encapsulated list of registered users
    private final List<User> users = new ArrayList<>();

    public RegistrationService() {
        users.add(new User("Existing User", "existing@ecommerce.com", "Pass@123"));
    }

    @Override
    public String getModuleName() {
        return "Registration Module";
    }

    public String registerUser(User user, String confirmPassword) {
        if (user == null || isNullOrEmpty(user.getName()) || isNullOrEmpty(user.getEmail())
                || isNullOrEmpty(user.getPassword()) || isNullOrEmpty(confirmPassword)) {
            return "All fields are required";
        }
        if (!user.getEmail().contains("@") || !user.getEmail().contains(".")) {
            return "Invalid email format";
        }

        // Loop through existing users to check if email is already registered
        for (User existingUser : users) {
            if (existingUser.getEmail().equalsIgnoreCase(user.getEmail())) {
                return "Email already registered";
            }
        }

        if (user.getPassword().length() < 6) {
            return "Password must be at least 6 characters";
        }
        if (!user.getPassword().equals(confirmPassword)) {
            return "Passwords do not match";
        }

        users.add(user);
        return "Registration successful";
    }

    public boolean isEmailRegistered(String email) {
        for (User existingUser : users) {
            if (existingUser.getEmail().equalsIgnoreCase(email)) {
                return true;
            }
        }
        return false;
    }
}
