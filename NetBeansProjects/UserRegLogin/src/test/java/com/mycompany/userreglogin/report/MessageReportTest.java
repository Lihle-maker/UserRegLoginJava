/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.userreglogin.report;

/**
 *
 * @author RC_Student_Lab
 */


import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

import com.mycompany.userreglogin.message.Message;
import com.mycompany.userreglogin.message.MessageHandler;
import java.util.List;

public class MessageReportTest {

    private MessageHandler messageHandler;
    private MessageReport messageReport;

    @Before
    public void setUp() {
        messageHandler = new MessageHandler();  // Initialize the MessageHandler
        messageReport = new MessageReport();  // Initialize the MessageReport
    }

    @Test
    public void testDisplayLongestMessage() {
        // Prepare test data
        Message message1 = new Message("+27834567890", "Short message", "Sent");
        Message message2 = new Message("+27838884567", "Long message, very long indeed", "Sent");
        
        messageHandler.sendMessage(message1);
        messageHandler.sendMessage(message2);

        // Test the longest message function
        String result = messageReport.displayLongestMessage(messageHandler.getSentMessages());
        
        // Assert the longest message is correctly found
        assertEquals("Longest Message: Long message, very long indeed", result);
    }

    @Test
    public void testSearchMessagesByRecipient() {
        // Prepare test data
        Message message1 = new Message("+27834567890", "Hello", "Sent");
        Message message2 = new Message("+27838884567", "Goodbye", "Sent");

        messageHandler.sendMessage(message1);
        messageHandler.sendMessage(message2);

        // Test searching for messages by recipient
        String result = messageReport.searchMessagesByRecipient(messageHandler.getSentMessages(), "+27838884567");
        
        // Assert the message was found for the recipient
        assertTrue(result.contains("Goodbye"));
    }

    @Test
    public void testDisplayMessageReport() {
        // Prepare test data
        Message message1 = new Message("+27834567890", "Message 1", "Sent");
        Message message2 = new Message("+27838884567", "Message 2", "Stored");

        messageHandler.sendMessage(message1);
        messageHandler.sendMessage(message2);

        List<String> messageIds = List.of(message1.getMessageId(), message2.getMessageId());
        List<String> messageHashes = List.of(message1.getMessageHash(), message2.getMessageHash());

        // Generate the report
        String report = messageReport.displayMessageReport(messageHandler.getSentMessages(), messageHashes, messageIds);

        // Assert that the report contains the required fields
        assertTrue(report.contains("Message ID:"));
        assertTrue(report.contains("Message Hash:"));
        assertTrue(report.contains("Recipient:"));
        assertTrue(report.contains("Message:"));
    }
}

