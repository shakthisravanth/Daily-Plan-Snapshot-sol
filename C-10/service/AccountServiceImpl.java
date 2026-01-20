package service;

import bank.Account;
import repository.AccountRepository;

public class AccountServiceImpl implements AccountService {

    private AccountRepository repository;

    public AccountServiceImpl(AccountRepository repository) {
        this.repository = repository;
    }

    @Override
    public void addAccount(Account account) {
        repository.addAccount(account);
    }

    @Override
    public void withdraw(int accountNumber, double amount) {
        Account acc = repository.findByAccountNumber(accountNumber);
        if (acc != null) {
            acc.withdraw(amount);
        } else {
            System.out.println("Account not found: " + accountNumber);
        }
    }

    @Override
    public void showAllAccounts() {
        for (Account acc : repository.getAllAccounts()) {
            acc.showAccountDetails();
        }
    }
}
