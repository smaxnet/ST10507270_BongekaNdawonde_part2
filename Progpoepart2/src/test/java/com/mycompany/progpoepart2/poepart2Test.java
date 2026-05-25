/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.progpoepart2;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author Student
 */
public class Progpoepart2Test {
    
    public Progpoepart2Test() {
    }
    
    @BeforeAll
    public static void setUpClass() {
    }
    
    @AfterAll
    public static void tearDownClass() {
    }
    
    @BeforeEach
    public void setUp() {
    }
    
    @AfterEach
    public void tearDown() {
    }

    /**
     * Test of CheckUsername method, of class Progpoepart2.
     */
    @Test
    public void testCheckUsername() {
        System.out.println("CheckUsername");
        String username = "";
        boolean expResult = false;
        boolean result = Progpoepart2.CheckUsername(username);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of CheckPassword method, of class Progpoepart2.
     */
    @Test
    public void testCheckPassword() {
        System.out.println("CheckPassword");
        String password = "";
        boolean expResult = false;
        boolean result = Progpoepart2.CheckPassword(password);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of CheckCellphoneNumber method, of class Progpoepart2.
     */
    @Test
    public void testCheckCellphoneNumber() {
        System.out.println("CheckCellphoneNumber");
        String cellphoneNumber = "";
        boolean expResult = false;
        boolean result = Progpoepart2.CheckCellphoneNumber(cellphoneNumber);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of registerUserValidation method, of class Progpoepart2.
     */
    @Test
    public void testRegisterUserValidation() {
        System.out.println("registerUserValidation");
        String username = "";
        String password = "";
        String expResult = "";
        String result = Progpoepart2.registerUserValidation(username, password);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of loginUserCheck method, of class Progpoepart2.
     */
    @Test
    public void testLoginUserCheck() {
        System.out.println("loginUserCheck");
        String username = "";
        String password = "";
        String storedUsername = "";
        String storedPassword = "";
        boolean expResult = false;
        boolean result = Progpoepart2.loginUserCheck(username, password, storedUsername, storedPassword);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of LoginStatus method, of class Progpoepart2.
     */
    @Test
    public void testLoginStatus() {
        System.out.println("LoginStatus");
        boolean status = false;
        String expResult = "";
        String result = Progpoepart2.LoginStatus(status);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of main method, of class Progpoepart2.
     */
    @Test
    public void testMain() {
        System.out.println("main");
        String[] args = null;
        Progpoepart2.main(args);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of printQuickChatLOGO method, of class Progpoepart2.
     */
    @Test
    public void testPrintQuickChatLOGO() {
        System.out.println("printQuickChatLOGO");
        Progpoepart2.printQuickChatLOGO();
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of Menu method, of class Progpoepart2.
     */
    @Test
    public void testMenu() {
        System.out.println("Menu");
        Progpoepart2.Menu();
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of registerUser method, of class Progpoepart2.
     */
    @Test
    public void testRegisterUser() {
        System.out.println("registerUser");
        Progpoepart2.registerUser();
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of isPasswordStrong method, of class Progpoepart2.
     */
    @Test
    public void testIsPasswordStrong() {
        System.out.println("isPasswordStrong");
        String password = "";
        boolean expResult = false;
        boolean result = Progpoepart2.isPasswordStrong(password);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of loginUser method, of class Progpoepart2.
     */
    @Test
    public void testLoginUser() {
        System.out.println("loginUser");
        Progpoepart2.loginUser();
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of showChatMenu method, of class Progpoepart2.
     */
    @Test
    public void testShowChatMenu() {
        System.out.println("showChatMenu");
        Progpoepart2.showChatMenu();
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of messageFormat method, of class Progpoepart2.
     */
    @Test
    public void testMessageFormat() {
        System.out.println("messageFormat");
        Progpoepart2.messageFormat();
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of sendMessage method, of class Progpoepart2.
     */
    @Test
    public void testSendMessage() {
        System.out.println("sendMessage");
        String from = "";
        String to = "";
        String text = "";
        String status = "";
        Progpoepart2.sendMessage(from, to, text, status);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of ConfirmMessage method, of class Progpoepart2.
     */
    @Test
    public void testConfirmMessage() {
        System.out.println("ConfirmMessage");
        Progpoepart2.Message msg = null;
        Progpoepart2.ConfirmMessage(msg);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of showRecentlySentMessages method, of class Progpoepart2.
     */
    @Test
    public void testShowRecentlySentMessages() {
        System.out.println("showRecentlySentMessages");
        Progpoepart2.showRecentlySentMessages();
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of showTotalMessages method, of class Progpoepart2.
     */
    @Test
    public void testShowTotalMessages() {
        System.out.println("showTotalMessages");
        Progpoepart2.showTotalMessages();
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of saveMessagesToFile method, of class Progpoepart2.
     */
    @Test
    public void testSaveMessagesToFile() {
        System.out.println("saveMessagesToFile");
        Progpoepart2.saveMessagesToFile();
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of exitChat method, of class Progpoepart2.
     */
    @Test
    public void testExitChat() {
        System.out.println("exitChat");
        Progpoepart2.exitChat();
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }
    
}
