/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.progpoepart2;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;
import java.util.regex.Pattern;



/**
 *
 * @author Student
 */
public class Progpoepart2 {
    
    static class Message {

        // ----- instance fields (unique per message) -----
        private String messageID;
        private int    messageNumber;
        private String recipient;
        private String messageText;
        private String messageHash;

        // ----- class-level (shared across all messages) -----
        static ArrayList<String> sentMessages        = new ArrayList<>();
        static ArrayList<String> storedMessages      = new ArrayList<>();
        static ArrayList<String> disregardedMessages = new ArrayList<>();
        static int totalSent = 0;

        
        public Message(int messageNumber, String recipient, String messageText) {
            this.messageNumber = messageNumber;
            this.recipient     = recipient;
            this.messageText   = messageText;
            this.messageID     = generateMessageID();
            this.messageHash   = createMessageHash();
        }

        
        private String generateMessageID() {
            Random rand = new Random();
            long id = (long)(rand.nextDouble() * 9_000_000_000L) + 1_000_000_000L;
            return String.valueOf(id);
        }

      
        public boolean checkMessageID() {
            if (messageID.length() <= 10) {
                return true;
            } else {
                return false;
            }
        }

        public String checkRecipientCell() {
            if (recipient.length() > 10) {
                return "Cell phone number is too long, please ensure that the number is no more than 10 characters.";
            }
            if (!recipient.startsWith("+") && !recipient.startsWith("0")) {
                return "Cell phone number must start with an international code (e.g. + or 0).";
            }
            return "Cell phone number successfully captured.";
        }

       
        public String createMessageHash() {
            String   idPart    = messageID.substring(0, 2);
            String[] words     = messageText.trim().split("\\s+");
            String   firstWord = words[0];
            String   lastWord  = words[words.length - 1];
            String   hash      = idPart + ":" + messageNumber + ":" + firstWord + lastWord;
            return hash.toUpperCase();
        }

      
        public String SentMessage(int choice) {
            if (choice == 1) {
                totalSent++;
                sentMessages.add(Messages());
                return "Message successfully sent.";

            } else if (choice == 2) {
                disregardedMessages.add(messageText);
                return "Press 0 to delete the message.";

            } else if (choice == 3) {
                String details = "Message ID: "   + messageID
                               + " | Hash: "      + messageHash
                               + " | To: "        + recipient
                               + " | Msg: "       + messageText;
                storedMessages.add(details);
                return "Message successfully stored.";

            } else {
                return "Invalid option selected. Select an option!!";
            }
        }

        public String Messages() {
            return "Message ID: "   + messageID
                 + "\nMessage Hash: " + messageHash
                 + "\nRecipient: "    + recipient
                 + "\nMessage: "      + messageText;
        }

       
        public static int returnTotalMessagess() {
            return totalSent;
        }

       
        public static void storeMessage(String filename) {
            try {
                java.io.FileWriter fw = new java.io.FileWriter(filename);
                fw.write("[\n");
                for (int i = 0; i < sentMessages.size(); i++) {
                    fw.write("  {\n");
                    fw.write("    \"message\": \""
                            + sentMessages.get(i)
                                          .replace("\n", " ")
                                          .replace("\"", "'")
                            + "\"");
                    fw.write("\n  }");
                    if (i < sentMessages.size() - 1) {
                        fw.write(",");
                    }
                    fw.write("\n");
                }
                fw.write("]\n");
                fw.close();
                System.out.println(" Messages saved to " + filename);
            } catch (Exception e) {
                System.out.println(" message not saved: " + e.getMessage());
            }
        }

        public String MessageID()   { return messageID;   }
        public String MessageHash() { return messageHash; }
        public String Recipient()   { return recipient;   }
        public String MessageText() { return messageText; }
    }
    
    static String  savedUsername    = "";
    static String  savedPassword    = "";
    static String  savedCellphone   = "";   
    static boolean isLoggedIn       = false;
    static Scanner scanner          = new Scanner(System.in);

    
    static int messagesSentSoFar = 0;
    static int maxMessages       = 0;


    // check if username contains "_" and max 5 characters
    public static boolean CheckUsername(String username) {
        return username.contains("_") && username.length() <= 5;
    }

    // check if password has at least 8 chars, capital letter, number, special char
    public static boolean CheckPassword(String password) {
        if (password.length() < 8) return false;
        boolean hasUpper   = false;
        boolean hasDigit   = false;
        boolean hasSpecial = false;
        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c))      hasUpper   = true;
            if (Character.isDigit(c))          hasDigit   = true;
            if (!Character.isLetterOrDigit(c)) hasSpecial = true;
        }
        return hasUpper && hasDigit && hasSpecial;
    }

    // check if the cellphone number is valid (+27 followed by 9 digits)
    public static boolean CheckCellphoneNumber(String cellphoneNumber) {
        String regex = "^\\+27\\d{9}$";
        return Pattern.matches(regex, cellphoneNumber);
    }

    // Register user and validate username and password
    public static String registerUserValidation(String username, String password) {
        if (!CheckUsername(username)) {
            return "Username is not correct.Must have_and max 5 chars";
        }
        if (!CheckPassword(password)) {
            return "Password is incorrect.Must have 8+ chars,capital letter,number and special char.";
        }
        return "Username and Password successfuly accepted.User registered!";
    }

    // Login user by checking stored username and password
    public static boolean loginUserCheck(String username, String password,
                                         String storedUsername, String storedPassword) {
        return username.equals(storedUsername) && password.equals(storedPassword);
    }

    // Show login message
    public static String LoginStatus(boolean status) {
        if (status) {
            return "LOGIN SUCCESSFUL!Welcome back!";
        } else {
            return "Username or password incorrect,please try again.";
        }
    }


   
    public static void main(String[] args) {

        printQuickChatLOGO();

        boolean appRunning = true;
        while (appRunning) {

            Menu();
            String Choice = scanner.nextLine().trim();

            if (Choice.equals("1")) {
                
                if (savedUsername.isEmpty()) {
                    System.out.println("\n  No account found. Please register first.\n");
                } else {
                    loginUser();
                    if (isLoggedIn) {
                        showChatMenu();
                    }
                }

            } else if (Choice.equals("2")) {
                
                if (!savedUsername.isEmpty()) {
                    System.out.println("\n  An account already exists. Please login.\n");
                } else {
                    registerUser();
                    System.out.println("\n  Registration successful! Please login to continue.\n");
                }

            } else if (Choice.equals("3")) {
                
              
                System.out.println("  Goodbye! Take care.");
                
                appRunning = false;

            } else {
                System.out.println("\n  Invalid option. Please choose 1, 2 or 3.\n");
            }
        }

        scanner.close();
    }


    
    static void printQuickChatLOGO() {
        System.out.println();
       System.out.println("   Q U I C K C H A T ");
        System.out.println("  Fast. Simple. Messaging.");
    }
    
    static void Menu() {
       
        System.out.println("  MAIN MENU   ");
       
        System.out.println("  1)  Login               ");
        System.out.println("  2)  Register            ");
        System.out.println("  3)  Exit                "); 
    }


    static void registerUser() {
        System.out.println();
       
        System.out.println("  CREATE YOUR OWN ACCOUNT ");
                
        while (true) {
            System.out.print("\n  Username : ");
            String username = scanner.nextLine().trim();

            if (CheckUsername(username)) {
                savedUsername = username;
                System.out.println("Username successfully captured.");
                break;
            } else {
                System.out.println("Username is not correctly formatted, please ensure that your username contains an underscore and is no more than 5 characters in length ");
              
            }
        }

        while (true) {
            System.out.print("  Password : ");
            String password = scanner.nextLine().trim();

            if (CheckPassword(password)) {
                savedPassword = password;
                System.out.println("Password successfully captured.");
                break;
            } else {
                System.out.println(" Password is not correctly formatted, please ensure that the password contains at least 8 characters, a capital letter, a number and a special character.");
                
            }
        }

        while (true) {
            System.out.print("  Cellphone number : ");
            String cellphone = scanner.nextLine().trim();

            if (CheckCellphoneNumber(cellphone)) {
                savedCellphone = cellphone;
                System.out.println("Cellphone number successfully added.");
                break;
            } else {
                System.out.println("Cellphone number incorrectly formatted or does not contain international code. Please enter +27 followed by 9 digits.");
               
            }
        }
    }
    static boolean isPasswordStrong(String password) {
        return CheckPassword(password);
    }

    static void loginUser() {
        
        System.out.println("  LOGIN  ");
       
        System.out.print("\n  Username: ");
        String inputUser = scanner.nextLine().trim();

        System.out.print("  Password: ");
        String inputPass = scanner.nextLine().trim();

        isLoggedIn = loginUserCheck(inputUser, inputPass, savedUsername, savedPassword);

        if (isLoggedIn) {
            System.out.println("\n Welcome " + savedUsername + ", it is great to see you again.");
        } else {
            System.out.println("\n Username or password incorrect, please try again.");
        }
        System.out.println();
    }


      
    static void showChatMenu() {
                 System.out.println("     Welcome to QuickChat.  ");
       System.out.print("\n  How many messages would you like to send ? ");
        while (true) {
            try {
                maxMessages = Integer.parseInt(scanner.nextLine().trim());
                if (maxMessages > 0) break;
                System.out.print("  Please enter a number greater than 0: ");
            } catch (NumberFormatException e) {
                System.out.print("  Incorrect number. Please enter a valid number: ");
            }
        }

        boolean chatRunning = true;

        while (chatRunning) {

            
            
            
    System.out.println("       QUICKCHAT MENU       ");
            
            System.out.println(" 1)  Send Message       ");
            System.out.println("  2)  Show Recently Sent Messages ");
            System.out.println(" 3)  Show Total Messages Sent  ");
            System.out.println("  4)  Save Messages to File ");
            System.out.println("  5)  Exit Chat  ");
            
            System.out.print("  > Choose an option: ");

            String ChooseOption = scanner.nextLine().trim();

            if (ChooseOption.equals("1")) {
                messageFormat();

            } else if (ChooseOption.equals("2")) {
                showRecentlySentMessages();

            } else if (ChooseOption.equals("3")) {
                showTotalMessages();
 } else if (ChooseOption.equals("4")) {
                saveMessagesToFile();
 } else if (ChooseOption.equals("5")) {
                exitChat();
                chatRunning = false;

            } else {
                System.out.println("\n  Invalid option. Please choose BETWEEN  1 to 5.\n");
            }
        }
    }


    
    static void messageFormat() {

    
        if (messagesSentSoFar >= maxMessages) {
            System.out.println("\n  You have reached your message limit of "
                    + maxMessages + " for this session.\n");
            return;
        }

        System.out.println();
        
        System.out.println("NEW MESSAGE");
        
        
        String recipient = "";
        while (true) {
            System.out.print("\n  To (cell number): ");
            recipient = scanner.nextLine().trim();

           
            Message Msg   = new Message(messagesSentSoFar + 1, recipient, "");
            String  cellphoneNumber = Msg.checkRecipientCell();

            if (cellphoneNumber.equals("Cell phone number successfully captured.")) {
                System.out.println("  cellphone captured " + cellphoneNumber);
                break;
            } else {
                System.out.println("  cellphone number not correctly  captured " + cellphoneNumber);
            }
        }

        
        String Text = "";
        while (true) {
            System.out.print("  Message: ");
            Text = scanner.nextLine().trim();

            if (Text.isEmpty()) {
                System.out.println("Message cannot be empty. Please try again.");
            } else if (Text.length() > 250) {
                System.out.println(" welcome Please enter a message of less than 250 characters.");
                System.out.println(" (Your message has " + Text.length() + " characters)");
            } else {
                break;
            }
        }

        
        Message newlyInsertedMessage = new Message(messagesSentSoFar + 1, recipient, Text);

       
        if (!newlyInsertedMessage.checkMessageID()) {
            System.out.println("Message ID incorrect. Please try again.");
            return;
        }

        
        sendMessage(savedUsername, recipient, Text, "Pending...");

        System.out.println("WHAT WOULD YOU LIKE TO DO?");
      
        System.out.println("  1)  Send Message    ");
        System.out.println(" 2)  Disregard Message (Delete) ");
        System.out.println("3)  Store Message (Send Later) ");
        
        System.out.print("  > Select an option: ");

        int Action = 0;
        try {
            Action= Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("  Invalid option,select option. Returning to chat menu.\n");
            return;
        }

       
        String result = newlyInsertedMessage.SentMessage(Action);
        System.out.println("\n  " + result);

        
        if (Action== 1) {
            
            messagesSentSoFar++;
            ConfirmMessage(newlyInsertedMessage);
            System.out.println(" 1)  Send Another Message ");
            System.out.println("  2)  Save Messages & Exit Chat");
            System.out.println("  3)  Back to Chat Menu");
            
       System.out.print("  > Select an option: ");

            String DecidesToChoose = scanner.nextLine().trim();

            if (DecidesToChoose.equals("1")) {
                messageFormat();   
            } else if (DecidesToChoose.equals("2")) {
                saveMessagesToFile();
                exitChat();
            }
            

        } else if (Action == 2) {
            
            System.out.print("\n  Press 0 to confirm deletion: ");
            String confirm = scanner.nextLine().trim();
            if (confirm.equals("0")) {
                System.out.println(" Message deleted successfully.\n");
            } else {
                System.out.println("Message not deleted. Return to the menu.\n");
            }

        } else if (Action== 3) {
            
            messagesSentSoFar++;
            System.out.println("  Your message has been stored and will be sent later.\n");
        }
    }


 
    static void sendMessage(String from, String to,
                                    String text, String status) {
        System.out.println();
        
        System.out.printf ("   From : %-36s%n", from);
        System.out.printf ("  To   : %-36s%n", to);
      
    }

    static void ConfirmMessage(Message msg) {
        System.out.println();
      
        System.out.println("  MESSAGE SENT SUCCESSFULLY");
     
        System.out.printf ("  Message ID   : %-28s %n", msg.MessageID());
        System.out.printf ("   Message Hash : %-28s %n", msg.MessageHash());
        System.out.printf ("   Recipient    : %-28s %n", msg.Recipient());
        System.out.println(" ");
        System.out.println(" Status       :message  Sent");
        System.out.println(" Coming soon.... ");
        System.out.println();
    }


   
    static void showRecentlySentMessages() {
        System.out.println();

        if (Message.sentMessages.isEmpty()) {
            System.out.println("  No messages sent yet.\n");
            return;
        }
        System.out.println("  show RECENTLY SENT MESSAGES ");
        

        for (int i = 0; i < Message.sentMessages.size(); i++) {
            System.out.println("\n  -- Message " + (i + 1) + " --");
            
            String[] lines = Message.sentMessages.get(i).split("\n");
            for (String line : lines) {
                System.out.println("  " + line);
            }
        }
        System.out.println();
    }


   
    static void showTotalMessages() {
        System.out.println();
       
        System.out.println(" MESSAGE brief");
        
        System.out.printf ("     Messages sent      : %-18d%n",
                Message.returnTotalMessagess());
        System.out.printf ("    Messages stored    : %-18d%n",
                Message.storedMessages.size());
        System.out.printf ("    Messages disregarded: %-17d%n",
                Message.disregardedMessages.size());
        System.out.println(" ");
       
    }


   
    static void saveMessagesToFile() {
        System.out.println();
        if (Message.sentMessages.isEmpty()) {
            System.out.println("  No sent messages to save.\n");
            return;
        }
        System.out.println("  Saving messages...");
        Message.storeMessage("messages.json");
        System.out.println();
    }


    
    static void exitChat() {
       
        System.out.println("  chat completed ");
        System.out.println("  ");

        showTotalMessages();

       
        if (!Message.sentMessages.isEmpty()) {
            System.out.println("  Auto-saving messages before exit...");
            Message.storeMessage("messages.json");
        }

        System.out.println("\n  Goodbye, " + savedUsername + "! See you next time.");
        System.out.println();

        
        isLoggedIn = false;
    }

    
}



