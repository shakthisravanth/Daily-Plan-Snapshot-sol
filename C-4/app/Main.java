package app;

import bank.SavingsAccount;
import bank.CurrentAccount;

public class Main {

    public static void main(String[] args) {

        System.out.println("---- Savings Account ----");
        SavingsAccount sa = new SavingsAccount(101, "Rahul", 5000);
        sa.withdraw(4500);   
        sa.withdraw(3000);   

        System.out.println("\n---- Current Account ----");
        CurrentAccount ca = new CurrentAccount(201, "Anita", 5000);
        ca.withdraw(4500);   
    }
}
