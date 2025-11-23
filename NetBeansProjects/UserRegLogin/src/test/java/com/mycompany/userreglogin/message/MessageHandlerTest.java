/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.userreglogin.message;

/**
 *
 * @author RC_Student_Lab
 */


import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

public class MessageHandlerTest {

    private MessageHandler messageHandler;

    @Before
    public void setUp() {
        messageHandler = new MessageHandler();  // Initialize the MessageHandler
    }

    @Test
    public void testSendMessage() {
        // Prepare test data
        Message message = new Message("+27834567890", "Hello", "Sent");
        messageHandler.sendMessage(message);

        // Assert the message is in the sentMessages list
        assertTrue("Message should be in sent messages", messageHandler.getSentMessages().contains(message));
    }

    @Test
    public void testStoreMessage() {
        // Prepare test data
        Message message = new Message("+27838884567", "Stored message", "Stored");
        messageHandler.sendMessage(message);

        // Assert the message is in the storedMessages list
        assertTrue("Message should be in stored messages", messageHandler.getStoredMessages().contains(message));
    }

    @Test
    public void testDisregardMessage() {
        // Prepare test data
        Message message = new Message("+27834567890", "Disregarded message", "Disregard");
        messageHandler.sendMessage(message);

        // Assert the message is in the disregardedMessages list
        assertTrue("Message should be in disregarded messages", messageHandler.getDisregardedMessages().contains(message));
    }

    @Test
    public void testDeleteMessageByHash() {
        // Prepare test data
        Message message = new Message("+27834567890", "Message to be deleted", "Sent");
        messageHandler.sendMessage(message);
        String messageHash = message.getMessageHash();
        
        // Assert message exists before deletion
        assertTrue("Message should be in sent messages", messageHandler.getSentMessages().contains(message));

        // Delete the message by hash
        messageHandler.deleteMessageByHash(messageHash);

        // Assert message no longer exists after deletion
        assertFalse("Message should be deleted from sent messages", messageHandler.getSentMessages().contains(message));
    }
}
