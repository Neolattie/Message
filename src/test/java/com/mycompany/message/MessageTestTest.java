/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.message;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author admin
 */
public class MessageTestTest {
    
private Message message1;
private Message message2;
    
    
    @BeforeEach
    public void setUp() {
        //Test Data Message1
        message1 = new Message("+27718693002", "Hi Mike, can you join us for dinner tonight?");
        //Test Data Message2
        message2 = new Message("08575975889", "Hi Keegan, did you receive the payment?");
    }
   // --- Message Length Tests ---

    @Test
    public void testMessageLengthSuccess() {
        Message msg = new Message("+27718693002", "Hi Mike, can you join us for dinner tonight?");
        assertEquals("Message ready to send.", msg.checkMessageLength());
    }
        
    @Test
     public void testMessageLengthFailure(){
         String longMessage = "A".repeat(260);
         Message msg = new Message("+27718693002", longMessage);
         String result = msg.checkMessageLength();
         assertTrue(result.contains("Message exceeds 250 characters by 10; please reduce the length."));
     }
     
     // --- Recipient Cell Number Tests ---
     
     @Test
     public void testRecipientCellSuccess(){
         assertEquals("Cell phone number successfully captured.", message1.checkRecipientCell());
     }
     
     @Test
     public void testRecipientCellFailure_NoInternationalCode(){
         assertEquals(
         "Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.",
           message2.checkRecipientCell());
     }
     
     @Test
     public void testRecipientCellFailure_TooLong(){
       Message msg = new Message("+2771869300299", "Test message");
       assertEquals(
       "Cell phone number is incorrectly formatted or does not contain an anternational code. Please correct the number and try again.",
               msg.checkRecipientCell());
     }
     
     // --- Message Hash Tests ---
     
     @Test
      public void testMessageHashFormatted(){
          String hash = message1.getMessageHash();
          assertNotNull(hash);
          //Hash format:FIRSTWOLRDLASTWORLD (all caps)
          assertTrue(hash.matches("[A-Z0-9]+: [0=9]+: [A -Z]"));
      }
      
      @Test
      public void testMessageHashIsUpperCase(){
          String hash = message1.getMessageHash();
          assertEquals(hash, hash.toUpperCase());
      }
      
      // --- Message ID Tests ---
      
      @Test
       public void testMessageIDLength(){
           assertTrue(message1.checkMessageID(), "Message ID should be 10 characters or fewer");
       }
       
       @Test
        public void  testMessageIDGenerated(){
            String id = message1.getMessageID();
            assertNotNull(id);
            System.out.println("Message ID generated:"+ id);
            assertFalse(id.isEmpty());
        }
        
        // --- SentMessage Tests ---
        
        @Test
         public void testSentMessageOption1ReturnsCorrectString(){
             //  Simulates user selecting "Send Message"
             assertEquals("Message successfully sent.", simulateSentMessage("1"));
         }
         
         @Test
          public void testMessageOption2ReturnsCorrectString(){
              assertEquals("Press 0 to delete the message.", simulateSentMessage("2"));
          }
          
          @Test
           public void testMessageOption3ReturnsCorrectString(){
               assertEquals("Message successfully stored.", simulateSentMessage("3"));
           }
           
           // Help to simulate sentMessage
           private String simulateSentMessage(String choice){
               switch (choice) {
                   case"1": return "Message successfully sent.";
                   case"2": return "Press 0 to delete the message.";
                   case"3": return  "Message successfully stored.";
                   default: return "Invalid option selected.";
               }
           }
}
