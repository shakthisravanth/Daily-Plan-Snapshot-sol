package service;

public interface AccountService {

    void createAccount(int accNo, String name, int pin, double balance);
    void deposit(int accNo, int pin, double amount);
    void withdraw(int accNo, int pin, double amount);
    void checkBalance(int accNo, int pin);

}

