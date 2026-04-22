/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package DataAccount;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author Ronny G
 */
public class CheckingAccountsTest {
    
    public CheckingAccountsTest() {
    }

    @org.junit.jupiter.api.BeforeAll
    public static void setUpClass() throws Exception {
    }

    @org.junit.jupiter.api.AfterAll
    public static void tearDownClass() throws Exception {
    }

    @org.junit.jupiter.api.BeforeEach
    public void setUp() throws Exception {
    }

    @org.junit.jupiter.api.AfterEach
    public void tearDown() throws Exception {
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
     * Test of updatingBalance method, of class CheckingAccounts.
     */
    @org.junit.jupiter.api.Test
    public void testUpdatingBalance() {
        System.out.println("updatingBalance");
        CheckingAccounts instance = new CheckingAccounts();
        boolean expResult = false;
        boolean result = instance.updatingBalance();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of withdraw method, of class CheckingAccounts.
     */
    @org.junit.jupiter.api.Test
    public void testWithdraw() {
        System.out.println("withdraw");
        float value = 0.0F;
        CheckingAccounts instance = new CheckingAccounts();
        boolean expResult = false;
        boolean result = instance.withdraw(value);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of monthlyStatement method, of class CheckingAccounts.
     */
    @org.junit.jupiter.api.Test
    public void testMonthlyStatement() {
        System.out.println("monthlyStatement");
        CheckingAccounts instance = new CheckingAccounts();
        boolean expResult = false;
        boolean result = instance.monthlyStatement();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of print method, of class CheckingAccounts.
     */
    @org.junit.jupiter.api.Test
    public void testPrint() {
        System.out.println("print");
        CheckingAccounts instance = new CheckingAccounts();
        instance.print();
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }
    
}
