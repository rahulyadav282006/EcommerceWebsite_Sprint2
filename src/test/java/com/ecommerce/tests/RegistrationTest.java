package com.ecommerce.tests;

import com.ecommerce.models.User;
import com.ecommerce.services.RegistrationService;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class RegistrationTest {
    private RegistrationService registrationService;

    @BeforeMethod
    public void setUp() {
        registrationService = new RegistrationService();
    }

    @Test(priority = 1)
    public void testBlankFieldsRegistration() {
        User blankUser = new User("", "", "");
        String result = registrationService.registerUser(blankUser, "");
        Assert.assertEquals(result, "All fields are required");
        System.out.println("Empty Registration Validation Passed");
    }

    @Test(priority = 2)
    public void testDuplicateEmailRegistration() {
        User duplicateUser = new User("Test User", "existing@ecommerce.com", "Pass@123");
        String result = registrationService.registerUser(duplicateUser, "Pass@123");
        Assert.assertEquals(result, "Email already registered");
        System.out.println("Existing Email Validation Passed");
    }

    @Test(priority = 3)
    public void testInvalidEmailFormat() {
        User invalidEmailUser = new User("Amit Verma", "amit-invalid-email", "Pass@123");
        String result = registrationService.registerUser(invalidEmailUser, "Pass@123");
        Assert.assertEquals(result, "Invalid email format");
        System.out.println("Invalid Email Validation Passed");
    }

    @Test(priority = 4)
    public void testPasswordMismatch() {
        User mismatchUser = new User("Neha Gupta", "neha@ecommerce.com", "Pass@123");
        String result = registrationService.registerUser(mismatchUser, "Different@123");
        Assert.assertEquals(result, "Passwords do not match");
        System.out.println("Password Mismatch Validation Passed");
    }

    @Test(priority = 5)
    public void testValidRegistration() {
        User newUser = new User("Priya Sharma", "priya@ecommerce.com", "Secure@123");
        String result = registrationService.registerUser(newUser, "Secure@123");
        Assert.assertEquals(result, "Registration successful");
        Assert.assertTrue(registrationService.isEmailRegistered("priya@ecommerce.com"));
        System.out.println("Registration Successful");
    }
}
