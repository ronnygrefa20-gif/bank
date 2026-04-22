/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DataAccount;

import bank.model.Account;

/**
 *
 * @author Ronny G
 */
public class Accounts {
    
    
    

    public boolean deposit(Account account ,float value){
        float newbalance = account.getBalance()+value;
        account.setBalance(newbalance);
        return true;
    
    }
    public boolean withdraw(float value){ 
        return true;
    
    }
    private float calculateInterest(){
        return 0.0F;
    
    }
    public boolean monthlyStatement(){
        return true;
    
    }
    public void print(Account account){
        System.out.println("saldo: "+account.getBalance());
        System.out.println("numero de deposito: "+ account.getNumberDeposits());
        System.out.println("numeros de retiros: "+ account.getNumberwithdrawals());
        System.out.println("interes anual: "+ account.getAnnualInterestRate());
        System.out.println("");
    
    }
}
