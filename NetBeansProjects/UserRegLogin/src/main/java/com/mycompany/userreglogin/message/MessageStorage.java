/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.userreglogin.message;

/**
 *
 * @author RC_Student_Lab
 */

import com.google.gson.Gson;
import com.mycompany.userreglogin.message.Message;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class MessageStorage {

    // Method to store messages in a JSON file
    public static void storeMessagesToJSON(List<Message> messages) {
        try (FileWriter writer = new FileWriter("messages.json")) {
            Gson gson = new Gson();
            gson.toJson(messages, writer);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Method to read messages from a JSON file
    public static List<Message> readMessagesFromJSON() {
        try (FileReader reader = new FileReader("messages.json")) {
            Gson gson = new Gson();
            // Deserialize the JSON file into a List of Message objects
            List<Message> messages = gson.fromJson(reader, List.class);
            return messages;
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
}

