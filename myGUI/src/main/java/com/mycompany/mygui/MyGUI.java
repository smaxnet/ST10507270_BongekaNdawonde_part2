/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mygui;
import javax .swing.JOptionPane;
/**
 *
 * @author Student
 */
public class MyGUI {

    public static void main(String[] args) {
        
        
        
        JOptionPane.showMessageDialog(null,"My name is bongeka");
        String name= JOptionPane.showInputDialog("enter your name ");
        int Mark1 =Integer.parseInt(JOptionPane.showInputDialog(null,"enter your mark1"));
        int Mark2 =Integer.parseInt(JOptionPane.showInputDialog(null,"enter your mark2"));
        int  Mark3 =Integer.parseInt(JOptionPane.showInputDialog(null,"enter your mark3 "));
         
         
         int average= Mark1 + Mark2 +Mark3/3;
        JOptionPane.showMessageDialog(null,average);
    }
}
