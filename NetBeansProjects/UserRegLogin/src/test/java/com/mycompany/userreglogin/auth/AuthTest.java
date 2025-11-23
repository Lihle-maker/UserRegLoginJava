/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.userreglogin.auth;

/**
 *
 * @author RC_Student_Lab
 */


import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

public class AuthTest {

    private Login login;      // Login class instance
    private Registration registration;  // Registration class instance

    @Before
    public void setUp() {
        // Before each test, initialize login and registration
        login = new Login();
        registration = new Registration();
    }

    // Test for Registration functionality
    @Test
    public void testRegistration() {
        registration.register("newUser", "newPass123");  // Register a new user
        assertTrue("User should exist after registration", registration.userExists("newUser"));
    }

    // Test for successful login functionality
    @Test
    public void testLoginSuccess() {
        // Add test user data directly to the login system
        login.authenticate("developer", "password123");
        assertTrue("Login should succeed with correct username and password",
                login.authenticate("developer", "password123"));
    }

    // Test for failed login functionality (incorrect password)
    @Test
    public void testLoginFailure() {
        assertFalse("Login should fail with incorrect username or password",
                login.authenticate("developer", "wrongpassword"));
    }
}

