package com.ecommerce.services;

import com.ecommerce.base.BaseService;

public class LogoutService extends BaseService {
    private boolean sessionActive;
    private String currentUserEmail;

    public LogoutService(String userEmail) {
        this.currentUserEmail = userEmail;
        this.sessionActive = !isNullOrEmpty(userEmail);
    }

    @Override
    public String getModuleName() {
        return "Logout Module";
    }

    public String logout() {
        if (!sessionActive) {
            return "No active session found";
        }
        sessionActive = false;
        currentUserEmail = null;
        return "Logout successful";
    }

    public boolean isSessionActive() {
        return sessionActive;
    }

    public String accessProtectedPage() {
        return sessionActive ? "Access granted" : "Redirected to Login page";
    }
}
