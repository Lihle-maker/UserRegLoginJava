/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.userreglogin.report;

/**
 *
 * @author RC_Student_Lab
 */


import com.mycompany.userreglogin.message.Message;
import java.util.List;

public class MessageReport {

    // Method to return the longest message
    public String displayLongestMessage(List<Message> sentMessages) {
        String longestMessage = "";
        for (Message message : sentMessages) {
            if (message.getMessageContent().length() > longestMessage.length()) {
                longestMessage = message.getMessageContent();  // Use getMessageContent() instead of getContent()
            }
        }
        return "Longest Message: " + longestMessage;
    }

    // Method to display a report of all sent messages
    public String displayMessageReport(List<Message> sentMessages, List<String> messageHashes, List<String> messageIds) {
        StringBuilder report = new StringBuilder();
        for (int i = 0; i < sentMessages.size(); i++) {
            Message message = sentMessages.get(i);
            report.append("Message ID: ").append(messageIds.get(i))
                    .append("\nMessage Hash: ").append(messageHashes.get(i))
                    .append("\nRecipient: ").append(message.getRecipient())
                    .append("\nMessage: ").append(message.getMessageContent())  // Use getMessageContent() here too
                    .append("\n\n");
        }
        return report.toString();
    }

    // Method to search for all messages sent to a particular recipient
    public String searchMessagesByRecipient(List<Message> sentMessages, String recipient) {
        StringBuilder messages = new StringBuilder();
        for (Message message : sentMessages) {
            if (message.getRecipient().equals(recipient)) {
                messages.append("Message: ").append(message.getMessageContent()).append("\n");  // Use getMessageContent() here
            }
        }
        return "Messages sent to " + recipient + ":\n" + messages.toString();
    }
}
