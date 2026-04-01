/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.prog1521;
import java.util.Scanner;
import java.util.regex.Pattern;
/**
 *
 * @author Student
 */

   
public class Prog1521part1{

    // check if username contains "_" and max 5 characters
    public static boolean CheckUsername(String username) {
        
        return username.contains("_") && username.length() <= 5; 
        
    }

    // check if password has atleast 8 chars,capital letter,number,special char
    public static boolean CheckPassword(String password) {
        String regex="^(?=,*{A-Z]) (?=.*\\d) (?=.*{@#$^&+=!]).{8,}$";
        return Pattern.matches(regex, password);
        
        
    }

    // check if the cellphone number is valid(+27 followed by 9 digits)
    public static boolean CheckCellphoneNumber(String cellphoneNumber) {
        String regex="\\+27\\d{9}$";
        return Pattern.matches(regex,cellphoneNumber);   
        
    }
       //Register user and validate username and password
    public static String registerUser(String username,String password){
        if (username.length()<5){
            return "Username is not correct.Must have_and max 5 chars";
        }
       if (password.length() < 5) {
            return("Password is incorrect.Must have 8+ chars,capital letter,number and special char.");
            
        } else {
            return("Username and Password successfuly accepted.User registered!");
            
        }
    }
    //Login user by checking stored username and password
    public static boolean loginUser(String username,String password,String storedusername,String storedPassword){
        return username.equals(storedusername) &&password.equals(storedPassword);
    }
            
         // show login message
    public static String returnLoginStatus(boolean status){
        if (status){
            return "LOGIN SUCCESSFUL!Welcome back!";
        }else {
            return "Username or password incorrect,please try again.";
        }
    }
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in); 
        String storedusername ="";
        String storedpassword ="";
        String cellphone ="";
        
        
        // Welcome message
        System.out.println("Welcome to Instagram!!");

        // Enter username
        System.out.println("Enter your Username:");
        String username = sc.nextLine();
        boolean UsernameValid = CheckUsername(username);
        
        if (!UsernameValid) {
            return; // 
        }

        // Enter password
        System.out.println("Enter your Password:");
        String password = sc.nextLine();
        boolean PasswordValid = CheckPassword(password);
        
        if (PasswordValid) {
            return;
        }

        // enter cellphone number
        System.out.println("Enter your Cellphone number:");
        String cellphoneNumber = sc.nextLine();
        boolean isCellphoneValid = CheckCellphoneNumber(cellphoneNumber);
        
        if (!isCellphoneValid) {
            return; 
        }
            if (cellphoneNumber.length() != 10) {
            return("Invalid cellphone number, please enter exactly 10 digits.");
            
        } else {
            return "Cellphone number accepted.";
            
        }
        // Final output
        System.out.println("Your information: Username = " + username + ", Password = " + password + ", Cellphone Number = " + cellphoneNumber);
    }
}

    
    

