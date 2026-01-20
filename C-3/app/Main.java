package app;

import bank.Account;

public class Main {

    public static void main(String[] args) {

        Account acc1 = new Account(1001, "Rahul", 5000.0);

        acc1.showAccountDetails();

        acc1.deposit(1000);      
        acc1.withdraw(2000);     
        acc1.withdraw(10000);    
    }
}
