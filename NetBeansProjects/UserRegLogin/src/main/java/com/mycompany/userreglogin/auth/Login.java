/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.userreglogin.auth;

/**
 *
 * @author RC_Student_Lab
 */


import java.util.HashMap;

public class Login {
    private HashMap<String, String> usersDatabase = new HashMap<>();

    public Login() {
        // Example user data for testing
        usersDatabase.put("developer", "password123");
    }

    public boolean authenticate(String username, String password) {
        return usersDatabase.containsKey(username) && usersDatabase.get(username).equals(password);
    }
}

