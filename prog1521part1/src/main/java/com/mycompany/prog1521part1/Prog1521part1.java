/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.prog1521part1;

import java.util.Scanner;

/**
 *
 * @author Student
 */
public class Prog1521part1 {
    public static boolean CheckUsername(String Username){
        return true;
            
       
   if (Username.length()<5)
                System.out.println("you have successfuly passed");

            if(Username.length()>5)
                System.out.println("you have unsuccessfuly passed");
            
    public static boolean CheckPassword(String Password){
        return true;
         Scanner sc = new Scanner(System.in);
         System.out.println("Enter your Password");
        
        if (Password.length()<5)
            System.out.println("correct password");
        if (Password.length()>5)
            System.out.println("incorrect password");
    } 
        
     public static boolean CheckCellphoneNumber(String CellphoneNumber){
         return true;
         
          Scanner sc = new Scanner(System.in);
               System.out.println("Enter your Cellphone number");
        String CellphoneNumber=sc.nextLine();
           
        }
        
     }
     
                
    
    }

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to Instagram!!"); 
        System.out.println("Welcome to Instagram!!");
        
        
         System.out.println("Enter your Username");
        String Username =sc.nextLine();
        
            if (Username.length()<5)
                System.out.println("you have successfuly passed");

            if(Username.length()>5)
                System.out.println("you have unsuccessfuly passed");
               
        System.out.println("Enter your Password");
        String Password =sc.nextLine();
        if (Password.length()<5)
            System.out.println("correct Password");
        if (Password.length()<5)
            System.out.println("wrong password");
        
        System.out.println("Enter your Cellphone number");
        String CellphoneNumber=sc.nextLine();
        
        
        System.out.println("Enter your :"+Username+Password+CellphoneNumber);
    }
}
