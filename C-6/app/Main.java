package app;

import bank.Account;
import bank.SavingsAccount;
import bank.CurrentAccount;

public class Main {

    public static void main(String[] args) {

        System.out.println("---- Using Polymorphism ----");

        Account acc1 = new SavingsAccount(101, "Rahul", 5000);
        Account acc2 = new CurrentAccount(201, "Anita", 5000);

        System.out.println("\nSavings Account Transaction:");
        acc1.withdraw(4500);   // should fail
        acc1.withdraw(3000);   // should pass

        System.out.println("\nCurrent Account Transaction:");
        acc2.withdraw(4500);   // should pass
    }
}
