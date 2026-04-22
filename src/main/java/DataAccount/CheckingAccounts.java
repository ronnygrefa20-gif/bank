/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DataAccount;

import bank.interfaces.DaoCheckingAccount;

/**
 *
 * @author Ronny G
 */
public class CheckingAccounts extends Accounts implements DaoCheckingAccount{
     
 
      
    @Override
    public boolean deposit(float value){
        return true;
    
    }
      @Override
    public boolean withdraw(float value){ 
        return true;
    
    }
      @Override
    public boolean monthlyStatement(){
        return true;
    
    }
      @Override
    public void print(){
        
    
    }

  
    
}
