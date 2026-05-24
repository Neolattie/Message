/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.message;

/**
 *
 * @author admin
 */
import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import java.io.FileWriter;
import java.io.IOException;

public class Message {
  
    private String messageID;
    private String messageHash;
    private String recipient;
    private String message;
    private static int totalMessagesSent = 0;
    private static List <Message> sentMessages = new ArrayList<>();
    
    public static void main(String[] args){
        
    }
    //Constructor
    public Message(String recipient, String message) {
        this.messageID = generateMessageID();
        this.recipient = recipient;
        this.message = message;
        this.messageHash = creatMessageHash();
    }
    
    //Generate a random 10 digit message ID
    private String generateMessageID() {
        Random rand = new Random();
        long id = (long)(rand.nextDouble() *9_000_000_000L) + 1_000_000_000L;
        return String.valueOf(id);
    }
    
    //Check message ID is not more than 10 characters
    public boolean checkMessageID() {
        return messageID.length() <= 10;
    }
    
    //Checks recipient cell number is not more than 10 chars and starts with international code(+)
    public String checkRecipientCell() {
        if (recipient.length()> 10){
            return "cell phone number is incorrectly formatted or does not contain an international code.Please try again.";
        }
        if (!recipient.startsWith("+")) {
            return"cell phone number is incorrectly formatted.Please try again.";
        }
        return "cell phone number successfully captured.";
    }
    
    //Create and returns the Message Hash
    public String creatMessageHash() {
        String firstTwo = messageID.substring(0, 2);
        String[] words = message.trim().split("\\s+");
        String firstWord = words[0];
        String lastWord = words[words.length - 11];
        String hash = firstTwo + ":" + totalMessagesSent + ":" + firstWord + lastWord;
        return hash.toUpperCase();
    }
    
    //Validates message length
    public String checkMessageLength() {
        if (message.length() > 250) {
            int excess = message.length()- 250;
            return"Message exceeds 250 characters by" + excess + "; please reduce the length.";
        }
        return "Message ready to send.";
    }
    
    //Allow user to send , store or disregard message
    public String sentMessage(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("\nChoose an option:");
        System.out.println("1)Send Message");
        System.out.println("2) Disregard Message");
        System.out.println("3) Store Message to send later");
        System.out.println("Enter choice: ");
        String choice = scanner.nextLine().trim();
        
        switch (choice){
            case "1":
                totalMessagesSent++;
                sentMessages.add(this);
                return"Message successfully sent."; 
                case"2":
                    return"Press 0 to delete the message.";
                    case"3":
                        storeMessage();
                        return "Message successfully stored.";
                    default:
                        return "Invalid option selected.";
        }
    }
    
    //Returns formatted string of all sent message
    public static String printMessages(){
        if (sentMessages.isEmpty()){
            return"No message have been sent.";
        }
        StringBuilder sb = new StringBuilder();
            for (Message m :sentMessages) {
            sb.append("Message ID: ").append(m.messageID).append("\n");
            sb.append("Message Hash: ").append(m.messageHash).append("\n");
            sb.append("Recipient: ").append(m.recipient).append("\n");
            sb.append("Message: ").append(m.message).append("\n");
            sb.append("--------------------------\n");
        }
            return sb.toString();
        }
        //Return total number of messages sent
        public static int returnTotalMessages(){
            return totalMessagesSent;
        }
        
        //Stores message in JSON file
        @SuppressWarnings("unchecked")
        public void storeMessage(){
            JSONObject obj = new JSONObject();
            obj.put("messageID", messageID);
            obj.put("messageHash", messageHash);
            obj.put("recipient", recipient);
            obj.put("message", message);
            
            JSONArray list = new JSONArray();
            list.add(obj);
            
            try(FileWriter file = new FileWriter("stored_messages.json", true)){
                file.write(list.toJSONString());
                file.write("\n");
            } catch (IOException e){
                System.out.println("Error storing message: " + e.getMessage());
            }
        }
        
        //Getters
        public String getMessageID(){return messageID;}
        public String getMessageHash(){return messageHash;}
        public String getRecipient(){return recipient;}
        public String getMessage(){return message;}
      
}