package repository;

import bank.Account;
import java.util.List;

public interface AccountRepository {

    void addAccount(Account account);

    Account findByAccountNumber(int accountNumber);

    List<Account> getAllAccounts();
}
