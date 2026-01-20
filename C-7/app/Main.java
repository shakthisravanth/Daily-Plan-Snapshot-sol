package app;

import bank.Account;
import bank.SavingsAccount;
import bank.CurrentAccount;

public class Main {

    public static void main(String[] args) {

        Account acc1 = new SavingsAccount(101, "Rahul", 5000);
        Account acc2 = new CurrentAccount(201, "Anita", 5000);

        acc1.showAccountDetails();

        ((SavingsAccount) acc1).showSavingsRules();

        acc1.withdraw(4500);
        acc2.withdraw(4500);
    }
}
