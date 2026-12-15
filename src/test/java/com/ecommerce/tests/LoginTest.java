package com.ecommerce.tests;

import com.ecommerce.services.LoginService;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LoginTest {
    private LoginService loginService;

    @BeforeMethod
    public void setUp() {
        loginService = new LoginService();
    }

    @Test(priority = 1)
    public void testEmptyCredentials() {
        String result = loginService.login("", "");
        Assert.assertEquals(result, "Email and password are required");
        System.out.println("Empty Login Validation Passed");
    }

    @Test(priority = 2)
    public void testInvalidPassword() {
        String result = loginService.login("user@ecommerce.com", "WrongPass");
        Assert.assertEquals(result, "Invalid password");
        Assert.assertFalse(loginService.isLoggedIn());
        System.out.println("Invalid Login Passed");
    }

    @Test(priority = 3)
    public void testUnregisteredEmail() {
        String result = loginService.login("unknown@ecommerce.com", "Pass@123");
        Assert.assertEquals(result, "User not registered");
        System.out.println("Unregistered Email Validation Passed");
    }

    @Test(priority = 4)
    public void testValidLogin() {
        String result = loginService.login("user@ecommerce.com", "Pass@123");
        Assert.assertEquals(result, "Login successful");
        Assert.assertTrue(loginService.isLoggedIn());
        System.out.println("Valid Login Passed");
        System.out.println("Login Status Verified");
    }
}
