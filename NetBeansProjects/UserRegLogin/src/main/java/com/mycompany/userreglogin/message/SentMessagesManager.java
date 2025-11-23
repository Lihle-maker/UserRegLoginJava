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

public class SentMessagesManager {

    private List<Message> sentMessages = new ArrayList<>();
    private List<String> messageHashes = new ArrayList<>();
    private List<String> messageIds = new ArrayList<>();

    public void addSentMessage(Message message) {
        sentMessages.add(message);
        messageHashes.add(message.getMessageHash());
        messageIds.add(message.getMessageId());
    }

    public List<Message> getSentMessages() {
        return sentMessages;
    }

    public List<String> getMessageHashes() {
        return messageHashes;
    }

    public List<String> getMessageIds() {
        return messageIds;
    }

    public void deleteMessageByHash(String messageHash) {
        int index = messageHashes.indexOf(messageHash);
        if (index != -1) {
            sentMessages.remove(index);
            messageHashes.remove(index);
            messageIds.remove(index);
        }
    }
}
