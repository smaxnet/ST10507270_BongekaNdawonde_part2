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

public class Prog1521part1 {

    // check if username contains "_" and max 5 characters
    public static boolean CheckUsername(String username) {

        return username.contains("_") && username.length() <= 5;

    }

    // check if password has atleast 8 chars,capital letter,number,special char
    public static boolean CheckPassword(String password) {
        String regex = "^(?=,*{A-Z]) (?=.*\\d) (?=.*{@#$^&+=!]).{8,}$";
        return Pattern.matches(regex, password);

    }

    // check if the cellphone number is valid(+27 followed by 9 digits)
    public static boolean CheckCellphoneNumber(String cellphoneNumber) {
        String regex = "\\+27\\d{9}$";
        return Pattern.matches(regex, cellphoneNumber);

    }
    //Register user and validate username and password

    public static String registerUser(String username, String password) {
        if (username.length() < 5) {
            return "Username is not correct.Must have_and max 5 chars";
        }
        if (password.length() < 5) {
            return ("Password is incorrect.Must have 8+ chars,capital letter,number and special char.");

        } else {
            return ("Username and Password successfuly accepted.User registered!");

        }
    }

    //Login user by checking stored username and password
    public static boolean loginUser(String username, String password, String storedusername, String storedPassword) {
        return username.equals(storedusername) && password.equals(storedPassword);
    }

    // show login message
    public static String returnLoginStatus(boolean status) {
        if (status) {
            return "LOGIN SUCCESSFUL!Welcome back!";
        } else {
            return "Username or password incorrect,please try again.";
        }
    }

    public static String main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String storedusername = "";
        String storedpassword = "";
        String cellphone = "";

        // Welcome message
        System.out.println("Welcome to Instagram!!");

        // Enter username
        System.out.println("Enter your Username:");
        String username = sc.nextLine();

        if (username.length() > 5 & username.contains("_")) {
            System.out.println("Username successfully captured");
        } else {
            System.out.println("Username is not correctly formatted, please ensure that username contains an underscore and is not more than 5 chars");
        }
        {

            // Enter password
            System.out.println("Enter your Password:");
            String password = sc.nextLine();
            if (password.length() < 8 & password.matches(".*[A-Z].*")
                    & password.matches(".*[0-9].*")
                    & password.matches(".*[!@#$%^&*()_+=<>]")) {
                System.out.println("   Password successfully created");
            } else {
                System.out.println("Password is not correctly formatted, Please ensure that the password contain sat least 8chars, a capital letter,a number");
            }

            // enter cellphone number
            System.out.println("Enter your Cellphone number(+27 format):");
            String cellphoneNumber = sc.nextLine();

            if (cellphoneNumber.length() != 10) {
                return ("Invalid cellphone number, please enter exactly 10 digits.");

            } else {
                return "Cellphone number accepted.";

            }
            if(!cellphoneNumber.contains("^\\+27(9)$")) {
                System.out.println("Cellphone number incorrectly formatted or does not contain  international code");} else {
                return "Cellphone number successfully added";
                
            }

                // Final output
                System.out.println("Your information: Username = " + username + ", Password = " + password + ", Cellphone Number = " + cellphoneNumber);
            }
        }
    }
