/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package bank.interfaces;

/**
 *
 * @author Ronny G
 */
public interface DaoCheckingAccount {
    
    public boolean deposit(float value);
         
    public boolean withdraw(float value);
         
    public boolean monthlyStatement();
         
    public void print();
    
}
