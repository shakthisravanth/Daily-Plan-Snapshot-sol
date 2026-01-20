package app;

import bank.Account;

public class Main {

    public static void main(String[] args) {

        Account acc1 = new Account(1001, "Rahul", 5000.0);

        acc1.showAccountDetails();
    }
}
