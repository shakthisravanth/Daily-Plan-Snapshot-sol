package repository;

import model.Account;

public interface AccountRepository {    
    void addAccount(Account account);
    Account findByAccountNumber(int accountNumber);
}
