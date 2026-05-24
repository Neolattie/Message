/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.message;


/**
 *
 * @author  admin
 */
import java.util.Scanner;

public class QuickChat {
     public static void main(String[] args){
         Scanner scanner = new Scanner(System.in);
         
         //Simulated login check
         System.out.print("Enter username: ");
         String username = scanner.nextLine();
         System.out.print("Enter password: ");
         String password = scanner.nextLine();
         
         if(!login(username, password)){
             System.out.println("Login failed. Exiting");
             return;
         }
         
         System.out.println("\nWelcome to QuickChat.");
         
         // Ask the user how many messages they would like to send
         System.out.print("How many message would you like to send?");
         int numMessages;
         try {
             numMessages = Integer.parseInt(scanner.nextLine().trim());
         } catch (NumberFormatException e){
             System.out.println("Invalid number. Exiting.");
             return;
         }
         
         boolean running = true;
         
         while (running){
         System.out.println("\n----MENU----");
         System.out.println("1) Send Messages");
         System.out.println("2) Show recently sent message(Coming Soon)");
         System.out.println("3) Quit");
         System.out.print("Select an option: ");
         String option = scanner.nextLine().trim();
         
         switch(option) {
             case"1":
                 sendMessages(scanner, numMessages);
                 break;
                 case"2":
                     System.out.println("Comimg Soon.");
                     break;
                     case"3":
                         running = false;
                         System.out.println("Goodbye!");
                         break;
                     default:
                         System.out.println("Invalid option.Please try again.");
         }
     }
         
         //Display total messages sent at the end
         System.out.println("\nTotal messages sent:" + Message.returnTotalMessages());
         
         //Display all messages sent
         System.out.println("\n---- Sent Messages ----");
         System.out.println(Message.printMessages());
         
         scanner.close();
     }
     
     //Login simulation
     private static boolean login(String username, String password){
         return !username.isEmpty() && !password.isEmpty();
     }
     
     private static void sendMessages(Scanner scanner, int numMessages){
         int messagesSentThisSession = 0;
         
         while (messagesSentThisSession < numMessages){
             System.out.println("\n---- Message"+(messagesSentThisSession + 1)+ "of" + numMessages + "----");
             
             //Get recipient
             String recipient;
             while (true){
                 System.out.print("Enter recipient cell number (with international code e.g. +27..): ");
                 recipient = scanner.nextLine().trim();
                 
                 //Temp message to validate
                 Message tempCheck = new Message(recipient, "check");
                 String cellCheck = tempCheck.checkRecipientCell();
                 if (cellCheck.equals("Cell phone number successfully captured.")){
                     System.out.println(cellCheck);
                     break;
                 } else {
                     System.out.println(cellCheck);
                 }
             }
             
             //Get message
             String messageText;
             while(true){
                 System.out.print("Enter your message(max 250 characters): ");
                 messageText = scanner.nextLine().trim();
                 Message tempMsg = new Message(recipient, messageText);
                 String lengthCheck = tempMsg.checkMessageLength();
                 if (lengthCheck.equals("Message ready to send.")){
                     System.out.println(lengthCheck);
                     break;
                 } else {
                     System.out.println(lengthCheck);
                     System.out.println("Please enter a message of less than 250 characters.");
                 }
             }
             
             // Create final message
             Message msg = new Message(recipient, messageText);
             
             System.out.println("\n---- Message Details ----");
             System.out.println("Message ID: "+ msg.getMessageID());
             System.out.println("MessageHash:"+ msg.getMessageHash());
             System.out.println("Recipient: "+ msg.getRecipient());
             System.out.println("Message:"+ msg.getMessage());
             
             // Send/Store/Disregard
             String result = msg.sentMessage();
             System.out.println(result);
             
             messagesSentThisSession++;
         }
         
         System.out.println("\nAll "+ numMessages + "messages processed.");
         System.out.println("Total messages sent so far:"+ Message.returnTotalMessages());
     }
}