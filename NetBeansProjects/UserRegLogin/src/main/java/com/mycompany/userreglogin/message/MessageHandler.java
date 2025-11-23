/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.userreglogin.message;

/**
 *
 * @author RC_Student_Lab
 */

import java.util.ArrayList;
import java.util.List;
import com.mycompany.userreglogin.message.MessageStorage;  // Import the MessageStorage class

public class MessageHandler {
    private List<Message> sentMessages = new ArrayList<>();
    private List<Message> disregardedMessages = new ArrayList<>();
    private List<Message> storedMessages = new ArrayList<>();

    // Method to send messages
    public void sendMessage(Message message) {
        if ("Sent".equalsIgnoreCase(message.getFlag())) {
            sentMessages.add(message);
        } else if ("Disregard".equalsIgnoreCase(message.getFlag())) {
            disregardedMessages.add(message);
        } else if ("Stored".equalsIgnoreCase(message.getFlag())) {
            storedMessages.add(message);
        }

        // Store the messages to JSON after each message is added
        MessageStorage.storeMessagesToJSON(sentMessages);
    }

    // Getter methods to retrieve the lists of messages
    public List<Message> getSentMessages() {
        return sentMessages;
    }

    public List<Message> getDisregardedMessages() {
        return disregardedMessages;
    }

    public List<Message> getStoredMessages() {
        return storedMessages;
    }

    // Methods to retrieve message hashes and message IDs
    public List<String> getMessageHashes() {
        List<String> hashes = new ArrayList<>();
        for (Message message : sentMessages) {
            hashes.add(message.getMessageHash());
        }
        return hashes;
    }

    public List<String> getMessageIds() {
        List<String> ids = new ArrayList<>();
        for (Message message : sentMessages) {
            ids.add(message.getMessageId());
        }
        return ids;
    }

    // Method to delete a message by its hash
    public void deleteMessageByHash(String messageHash) {
        for (int i = 0; i < sentMessages.size(); i++) {
            if (sentMessages.get(i).getMessageHash().equals(messageHash)) {
                sentMessages.remove(i);
                break;
            }
        }
    }
}
