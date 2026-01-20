package ui;

import bank.Account;
import bank.SavingsAccount;
import bank.CurrentAccount;
import repository.InMemoryAccountRepository;
import service.AccountService;
import service.AccountServiceImpl;

public class BankingUI {

    public void start() {

        AccountService service =
            new AccountServiceImpl(new InMemoryAccountRepository());

        Account acc1 = new SavingsAccount(101, "Rahul", 5000);
        Account acc2 = new CurrentAccount(201, "Anita", 5000);

        service.addAccount(acc1);
        service.addAccount(acc2);

        System.out.println("---- Account Details ----");
        service.showAllAccounts();

        System.out.println("---- Transactions ----");
        service.withdraw(101, 4500);
        service.withdraw(201, 4500);
    }
}
