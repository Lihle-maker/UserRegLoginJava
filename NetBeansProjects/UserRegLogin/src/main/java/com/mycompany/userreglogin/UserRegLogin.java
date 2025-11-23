/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.userreglogin;

import java.util.Scanner;
import com.mycompany.userreglogin.auth.Login;
import com.mycompany.userreglogin.auth.Registration;
import com.mycompany.userreglogin.message.MessageHandler;
import com.mycompany.userreglogin.report.MessageReport;
import com.mycompany.userreglogin.message.Message;
import com.mycompany.userreglogin.message.MessageStorage;  // Import this for MessageStorage
import java.util.List;  // Import List

public class UserRegLogin {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to the User Registration and Login System!");

        // Part 1: User Registration and Login
        System.out.println("Please choose an option: ");
        System.out.println("1. Register");
        System.out.println("2. Login");
        int choice = scanner.nextInt();
        
        Login login = new Login();
        Registration registration = new Registration();
        
        if (choice == 1) {
            // Registration
            System.out.println("Enter username:");
            String username = scanner.next();
            System.out.println("Enter password:");
            String password = scanner.next();
            registration.register(username, password);
            System.out.println("Registration successful!");
        } else if (choice == 2) {
            // Login
            System.out.println("Enter username:");
            String username = scanner.next();
            System.out.println("Enter password:");
            String password = scanner.next();
            
            if (login.authenticate(username, password)) {
                System.out.println("Login successful!");
                // After successful login, proceed to message handling
                messageHandling();
            } else {
                System.out.println("Login failed. Please try again.");
            }
        } else {
            System.out.println("Invalid option. Please choose 1 for Registration or 2 for Login.");
        }
    }

    public static void messageHandling() {
        Scanner scanner = new Scanner(System.in);
        MessageHandler messageHandler = new MessageHandler();
        MessageReport messageReport = new MessageReport();

        System.out.println("\nMessage Handling System");
        System.out.println("Choose an option:");
        System.out.println("1. Send Message");
        System.out.println("2. Display Longest Message");
        System.out.println("3. Display Messages by Recipient");
        System.out.println("4. Display Message Report");
        System.out.println("5. Exit");

        int choice = scanner.nextInt();

        switch (choice) {
            case 1:
                // Send a message
                System.out.println("Enter recipient phone number:");
                String recipient = scanner.next();
                System.out.println("Enter message content:");
                String content = scanner.next();
                System.out.println("Enter message status (Sent, Disregard, Stored):");
                String status = scanner.next();
                messageHandler.sendMessage(new Message(recipient, content, status));
                System.out.println("Message sent successfully!");

                // After sending, read messages from JSON to verify
                List<Message> messagesFromJson = MessageStorage.readMessagesFromJSON();
                System.out.println("Messages read from JSON:");
                if (messagesFromJson != null) {
                    for (Message msg : messagesFromJson) {
                        System.out.println(msg.getMessageContent());
                    }
                }
                break;

            case 2:
                // Display longest message
                String longestMessage = messageReport.displayLongestMessage(messageHandler.getSentMessages());
                System.out.println(longestMessage);
                break;

            case 3:
                // Display messages by recipient
                System.out.println("Enter recipient phone number:");
                String searchRecipient = scanner.next();
                String searchResult = messageReport.searchMessagesByRecipient(messageHandler.getSentMessages(), searchRecipient);
                System.out.println(searchResult);
                break;

            case 4:
                // Display message report
                String report = messageReport.displayMessageReport(
                        messageHandler.getSentMessages(),
                        messageHandler.getMessageHashes(),
                        messageHandler.getMessageIds()
                );
                System.out.println(report);
                break;

            case 5:
                System.out.println("Exiting...");
                break;

            default:
                System.out.println("Invalid option. Please try again.");
        }
    }
}
