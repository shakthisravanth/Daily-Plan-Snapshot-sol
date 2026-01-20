package service;

import bank.Account;

public interface AccountService {

    void addAccount(Account account);

    void withdraw(int accountNumber, double amount);

    void showAllAccounts();
}
