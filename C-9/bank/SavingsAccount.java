package bank;

public class SavingsAccount extends Account {

    private static final double MIN_BALANCE = 1000;
    private static final double INTEREST_RATE = 4.0;

    public SavingsAccount(int accountNumber, String holderName, double balance) {
        super(accountNumber, holderName, balance);
    }

    public void showSavingsRules() {
        System.out.println("Savings Account Rules:");
        System.out.println("Minimum Balance : " + MIN_BALANCE);
        System.out.println("Interest Rate   : " + INTEREST_RATE + "%");
        System.out.println();
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount");
        }
        else if (balance - amount < MIN_BALANCE) {
            System.out.println("Withdrawal denied. Minimum balance of 1000 must be maintained.");
        }
        else {
            balance -= amount;
            System.out.println("Withdrawal successful. Remaining balance: " + balance);
        }
    }
}
