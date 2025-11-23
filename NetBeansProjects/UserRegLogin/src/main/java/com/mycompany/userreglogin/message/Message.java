/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.userreglogin.message;



import java.util.Random;

public class Message {

    private String messageId;        // The unique ID for the message
    private String messageHash;      // The hash of the message
    private String recipient;        // Recipient's phone number
    private String messageContent;   // Content of the message
    private String flag;             // Status of the message (Sent, Disregard, Stored)

    // Constructor to initialize the message
    public Message(String recipient, String messageContent, String flag) {
        this.messageId = generateMessageId();  // Generate unique ID
        this.messageHash = generateMessageHash(messageContent);  // Generate message hash
        this.recipient = recipient;
        this.messageContent = messageContent;
        this.flag = flag;
    }

    // Method to generate a random Message ID
    private String generateMessageId() {
        Random random = new Random();
        return String.valueOf(random.nextInt(1000000000));  // Random 9-digit message ID
    }

    // Method to generate a message hash based on content
    private String generateMessageHash(String messageContent) {
        return messageContent.substring(0, 2) + ":" + messageContent.length() + ":" + messageContent.charAt(0);  // Simple hash using content
    }

    // Getter methods
    public String getMessageId() {
        return messageId;
    }

    public String getMessageHash() {
        return messageHash;
    }

    public String getRecipient() {
        return recipient;
    }

    public String getMessageContent() {
        return messageContent;
    }

    public String getFlag() {
        return flag;
    }
}
