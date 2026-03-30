/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.myfirstjavaproject;
import java.util.Scanner;
/**
 *
 * @author Student
 */
public class Myfirstjavaproject {

        
        
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
         System.out.println("Enter your Student number");
        String StudentNumber=sc.nextLine();
        System.out.println("Enter your Student age");
        int StudentAge=sc.nextInt();
        System.out.println("Enter your Qualification");
        String Qualification =sc.nextLine();
        
        
        
        System.out.println("Student:"+StudentNumber+StudentAge+Qualification );
    }
}
