/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.prog1521;
import java.util.Scanner;
/**
 *
 * @author Student
 */

   
public class Prog1521 {

    // Method to check the username
    public static boolean CheckUsername(String username) {
        if (username.length() < 5) {
            System.out.println("Username too short, please enter at least 5 characters.");
            return false;
        } else {
            System.out.println("Username accepted.");
            return true;
        }
    }

    // Method to check the password
    public static boolean CheckPassword(String password) {
        if (password.length() < 5) {
            System.out.println("Password too short, please enter at least 5 characters.");
            return false;
        } else {
            System.out.println("Password accepted.");
            return true;
        }
    }

    // Method to check the cellphone number
    public static boolean CheckCellphoneNumber(String cellphoneNumber) {
        if (cellphoneNumber.length() != 10) {
            System.out.println("Invalid cellphone number, please enter exactly 10 digits.");
            return false;
        } else {
            System.out.println("Cellphone number accepted.");
            return true;
        }
    }

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in); // Only initialize Scanner once
        
        // Welcome message
        System.out.println("Welcome to Instagram!!");

        // Input username
        System.out.println("Enter your Username:");
        String username = sc.nextLine();
        boolean isUsernameValid = CheckUsername(username);
        
        if (!isUsernameValid) {
            return; // Exit program if username is invalid
        }

        // Input password
        System.out.println("Enter your Password:");
        String password = sc.nextLine();
        boolean isPasswordValid = CheckPassword(password);
        
        if (!isPasswordValid) {
            return; // Exit program if password is invalid
        }

        // Input cellphone number
        System.out.println("Enter your Cellphone number:");
        String cellphoneNumber = sc.nextLine();
        boolean isCellphoneValid = CheckCellphoneNumber(cellphoneNumber);
        
        if (!isCellphoneValid) {
            return; // Exit program if cellphone number is invalid
        }

        // Final output
        System.out.println("Your information: Username = " + username + ", Password = " + password + ", Cellphone Number = " + cellphoneNumber);
    }
}

    
    

