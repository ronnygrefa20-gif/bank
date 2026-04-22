/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/EmptyTestNGTest.java to edit this template
 */
package DataAccount;

import static org.testng.Assert.*;

/**
 *
 * @author Ronny G
 */
public class CheckingAccountsNGTest {
    
    public CheckingAccountsNGTest() {
    }

    @org.testng.annotations.BeforeClass
    public static void setUpClass() throws Exception {
    }

    @org.testng.annotations.AfterClass
    public static void tearDownClass() throws Exception {
    }

    @org.testng.annotations.BeforeMethod
    public void setUpMethod() throws Exception {
    }

    @org.testng.annotations.AfterMethod
    public void tearDownMethod() throws Exception {
    }

    /**
     * Test of updatingBalance method, of class CheckingAccounts.
     */
    @org.testng.annotations.Test
    public void testUpdatingBalance() {
        System.out.println("updatingBalance");
        CheckingAccounts instance = new CheckingAccounts();
        boolean expResult = false;
        boolean result = instance.updatingBalance();
        assertEquals(result, expResult);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of withdraw method, of class CheckingAccounts.
     */
    @org.testng.annotations.Test
    public void testWithdraw() {
        System.out.println("withdraw");
        float value = 0.0F;
        CheckingAccounts instance = new CheckingAccounts();
        boolean expResult = false;
        boolean result = instance.withdraw(value);
        assertEquals(result, expResult);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of monthlyStatement method, of class CheckingAccounts.
     */
    @org.testng.annotations.Test
    public void testMonthlyStatement() {
        System.out.println("monthlyStatement");
        CheckingAccounts instance = new CheckingAccounts();
        boolean expResult = false;
        boolean result = instance.monthlyStatement();
        assertEquals(result, expResult);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of print method, of class CheckingAccounts.
     */
    @org.testng.annotations.Test
    public void testPrint() {
        System.out.println("print");
        CheckingAccounts instance = new CheckingAccounts();
        instance.print();
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }
    
}
