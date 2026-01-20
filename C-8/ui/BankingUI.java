package ui;

import bank.Account;
import bank.SavingsAccount;
import bank.CurrentAccount;

public class BankingUI {

    public void start() {

        Account acc1 = new SavingsAccount(101, "Rahul", 5000);
        Account acc2 = new CurrentAccount(201, "Anita", 5000);

        System.out.println("---- Account Details ----");
        acc1.showAccountDetails();

        System.out.println("---- Savings Rules ----");
        ((SavingsAccount) acc1).showSavingsRules();

        System.out.println("---- Transactions ----");
        acc1.withdraw(4500);
        acc2.withdraw(4500);
    }
}
