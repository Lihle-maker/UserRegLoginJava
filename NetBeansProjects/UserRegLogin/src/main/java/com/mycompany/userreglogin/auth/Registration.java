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

public class Registration {
    private HashMap<String, String> usersDatabase = new HashMap<>();

    public void register(String username, String password) {
        if (!usersDatabase.containsKey(username)) {
            usersDatabase.put(username, password);
        } else {
            throw new IllegalArgumentException("User already exists.");
        }
    }

    public boolean userExists(String username) {
        return usersDatabase.containsKey(username);
    }
}
