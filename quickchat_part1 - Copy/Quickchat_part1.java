/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.quickchat_part1;

import java.util.Scanner;



public class Quickchat_part1 {

   
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        Login.doRegistration(scanner);
        
        boolean loggedIn = false;
        int attempts = 0;
        while (!loggedIn && attempts < 3) {
            loggedIn = Login.doLogin(scanner);
            if (!loggedIn) {
                attempts++;
                System.out.println("Login failed. Attempts remaining: " + (3 - attempts));
            }
        }
        
        if (!loggedIn) {
            System.out.println("Too many failed login attempts. Exiting.");
            return;
        }
        
        System.out.println("\nWelcome to QuickChat.");
        
        int numMessages = 0;
        while (numMessages <= 0) {
            System.out.print("\nHow many messages would you like to send? ");
            try {
                numMessages = Integer.parseInt(scanner.nextLine().trim());
                if (numMessages <= 0) System.out.println("Please enter a positive number.");
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
        
        int messageCounter = 0;
        boolean running = true;
        
        while (running) {
            System.out.println("\n--- QuickChat Menu ---");
            System.out.println("1) Send Messages");
            System.out.println("2) Show recently sent messages");
            System.out.println("3) Quit");
            System.out.print("Choose an option: ");
            
            String choice = scanner.nextLine().trim();
            
            switch (choice) {
                case "1":
                    if (messageCounter >= numMessages) {
                        System.out.println("You have already sent all " + numMessages + " message(s).");
                        break;
                    }
                    
                    while (messageCounter < numMessages) {
                        messageCounter++;
                        System.out.println("\n--- Message " + messageCounter + " of " + numMessages + " ---");
                        
                        String recipient = "";
                        while (true) {
                            System.out.print("Enter recipient cell number (+27 and 12 digits): ");
                            recipient = scanner.nextLine().trim();
                            if (recipient.startsWith("+27") && recipient.length() == 12) {
                                System.out.println("Cell phone number successfully captured.");
                                break;
                            } else {
                                System.out.println("Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.");
                            }
                        }
                        
                        String messageText = "";
                        while (true) {
                            System.out.print("Enter your message (max 250 characters): ");
                            messageText = scanner.nextLine();
                            if (messageText.length() <= 250) {
                                System.out.println("Message ready to send.");
                                break;
                            } else {
                                int excess = messageText.length() - 250;
                                System.out.println("Message exceeds 250 characters by " + excess + "; please reduce the size.");
                            }
                        }
                        
                        Message msg = new Message(recipient, messageText, messageCounter);
                        
                        System.out.println("\nMessage ID generated: " + msg.getMessageID());
                        System.out.println("Message Hash: " + msg.getMessageHash());
                        
                        System.out.println("\nWhat would you like to do with this message?");
                        System.out.println("1) Send Message");
                        System.out.println("2) Disregard Message");
                        System.out.println("3) Store Message to send later");
                        System.out.print("Choose: ");
                        
                        int sendChoice = 2;
                        try {
                            sendChoice = Integer.parseInt(scanner.nextLine().trim());
                        } catch (NumberFormatException e) {
                            sendChoice = 2;
                        }
                        
                        System.out.println(msg.SentMessage(sendChoice));
                    }
                    
                    System.out.println(Message.printMessages());
                    System.out.println("Total messages sent: " + Message.returnTotalMessages());
                    break;
                    
                case "2":
                    System.out.println("Coming Soon.");
                    break;
                    
                case "3":
                    running = false;
                    System.out.println("Thank you for using QuickChat. Goodbye!");
                    break;
                    
                default:
                    System.out.println("Invalid option. Please choose 1, 2, or 3.");
            }
        }
        
        scanner.close();
    }
}