/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package ec.edu.espoch.bankjava;

import DataAccount.Accounts;
import bank.model.Account;

/**
 *
 * @author Ronny G
 */
public class BankJava {

    public static void main(String[] args) {
        Accounts accounts =new Accounts();
        Account account = new Account(10,5);
        accounts.print(account);
        
        
       
    }
}
