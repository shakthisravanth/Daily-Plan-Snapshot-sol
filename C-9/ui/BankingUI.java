package ui;

import bank.Account;
import bank.SavingsAccount;
import bank.CurrentAccount;
import repository.AccountRepository;
import repository.InMemoryAccountRepository;

public class BankingUI {

    public void start() {

        AccountRepository repository = new InMemoryAccountRepository();

        Account acc1 = new SavingsAccount(101, "Rahul", 5000);
        Account acc2 = new CurrentAccount(201, "Anita", 5000);

        repository.addAccount(acc1);
        repository.addAccount(acc2);

        System.out.println("---- Account Details ----");
        for (Account acc : repository.getAllAccounts()) {
            acc.showAccountDetails();
        }

        System.out.println("---- Transactions ----");
        repository.findByAccountNumber(101).withdraw(4500);
        repository.findByAccountNumber(201).withdraw(4500);
    }
}
