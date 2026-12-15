package com.ecommerce.tests;

import com.ecommerce.services.LogoutService;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LogoutTest {

    @Test(priority = 1)
    public void testLogoutWithoutLogin() {
        LogoutService logoutService = new LogoutService("");
        Assert.assertEquals(logoutService.logout(), "No active session found");
        System.out.println("Logout Without Login Rejected");
    }

    @Test(priority = 2)
    public void testSuccessfulLogout() {
        LogoutService logoutService = new LogoutService("user@ecommerce.com");
        Assert.assertTrue(logoutService.isSessionActive());

        String result = logoutService.logout();
        Assert.assertEquals(result, "Logout successful");
        Assert.assertFalse(logoutService.isSessionActive());
        System.out.println("Logout Successful");
    }

    @Test(priority = 3)
    public void testAccessProtectedPageAfterLogout() {
        LogoutService logoutService = new LogoutService("user@ecommerce.com");
        logoutService.logout();

        Assert.assertEquals(logoutService.accessProtectedPage(), "Redirected to Login page");
        System.out.println("Logout Status Verified");
    }
}
