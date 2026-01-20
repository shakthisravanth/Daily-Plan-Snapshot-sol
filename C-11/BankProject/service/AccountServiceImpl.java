package service;

import model.Account;
import repository.AccountRepository;

public class AccountServiceImpl implements AccountService {

    private AccountRepository repo;

    public AccountServiceImpl(AccountRepository repo) {

        this.repo = repo;

    }

    public void createAccount(int accNo, String name, int pin, double balance) {

        repo.addAccount(new Account(accNo, name, pin, balance));
        System.out.println("Account created successfully.");
    
    }

    public void deposit(int accNo, int pin, double amount) {

        Account acc = repo.findByAccountNumber(accNo);
        if (acc != null && acc.getPin() == pin) {
            acc.deposit(amount);
            System.out.println("Deposit successful.");
        } else {
            System.out.println("Invalid account or PIN.");
        }

    }

    public void withdraw(int accNo, int pin, double amount) {

        Account acc = repo.findByAccountNumber(accNo);
        if (acc != null && acc.getPin() == pin) {
            if (acc.withdraw(amount)) {
                System.out.println("Withdrawal successful.");
            } else {
                System.out.println("Insufficient balance.");
            }
        } else {
            System.out.println("Invalid account or PIN.");
        }

    }

    public void checkBalance(int accNo, int pin) {

        Account acc = repo.findByAccountNumber(accNo);
        if (acc != null && acc.getPin() == pin) {
            System.out.println("Current balance: " + acc.getBalance());
        } else {
            System.out.println("Invalid account or PIN.");
        }
        
    }

}
