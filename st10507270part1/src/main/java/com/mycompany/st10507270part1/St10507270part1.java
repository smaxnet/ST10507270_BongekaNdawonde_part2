/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.st10507270part1;



import java.util.Scanner;
import java.util.regex.Pattern;


/**
 *
 * @author Student
 */
public class St10507270part1 {
    
   



    static Scanner input = new Scanner(System.in);
//-----------Static Method------------
    // Method to check username contains “_” and max 5 characteristics
    public static boolean checkUserName(String username) {
        return username.contains("_") && username.length() <= 5;
    }

    // Method to check password complexity has atleast 8 ,capital letter,number,special char
    public static boolean checkPasswordComplexity(String password) {
        String regex = "^(?=.*[A-Z])(?=.*[0-9])(?=.*[^a-zA-Z0-9]).{8,}$";
        return Pattern.matches(regex, password);
    }

    // Method to check South African cell number (+27 followed by 9 digits) 
    public static boolean checkCellPhoneNumber(String phone) {
        String regex = "^\\+27\\d{9}$";
        return Pattern.matches(regex, phone);
    }
    
    //--------Main 
    public static void main(String[] args) {
        
        //-------------- REGISTRATION method-------------------
        System.out.println("=== Registration ===");

        System.out.print("Enter username: ");
        String username = input.nextLine();

        if (checkUserName(username)) {
            System.out.println("Username successfully captured.");
        } else {
            System.out.println("Username is not correctly formatted; please ensure that your username contains an underscore and is no more than five characters long.");
        }

        System.out.print("Enter password: ");
        String password = input.nextLine();

        if (checkPasswordComplexity(password)) {
            System.out.println("Password successfully captured.");
        } else {
            System.out.println("Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number and a special character.");
        }

        System.out.print("Enter cell phone number: ");
        String phone = input.nextLine();

        if (checkCellPhoneNumber(phone)) {
            System.out.println("Cell phone number successfully added.");
        } else {
            System.out.println("Cell phone number incorrectly formatted or does not contain international code.");
        }

        //----------------- LOGIN method--------------------
        System.out.println("\n=== Login ===");
 
        System.out.print("Enter username: ");
        String loginUser = input.nextLine();

        System.out.print("Enter password: ");
        String loginPass = input.nextLine();

	System.out.print("Enter first name: ");
        String firstname = input.nextLine();

	System.out.print("Enter last name: ");
        String lastname = input.nextLine();


        if (loginUser.equals(username) && loginPass.equals(password)) {
            System.out.println("Welcome"+firstname+ ","+ lastname+"it is great to see you again.");
        } else {
            System.out.println("Username or password incorrect, please try again.");
        }
        
    }




    
}
