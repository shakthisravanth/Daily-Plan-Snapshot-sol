package ui;

import java.util.Scanner;
import repository.InMemoryAccountRepository;
import service.AccountService;
import service.AccountServiceImpl;

public class BankingUI {

    public void start() {

        Scanner sc = new Scanner(System.in);
        AccountService service =
            new AccountServiceImpl(new InMemoryAccountRepository());

        while (true) {
            System.out.println("\n=== BANK MENU ===");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Check Balance");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Account No: ");
                    int acc = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Name: ");
                    String name = sc.nextLine();

                    System.out.print("PIN: ");
                    int pin = sc.nextInt();

                    System.out.print("Initial Balance: ");
                    double bal = sc.nextDouble();

                    service.createAccount(acc, name, pin, bal);
                    break;

                case 2:
                    System.out.print("Account No: ");
                    acc = sc.nextInt();

                    System.out.print("PIN: ");
                    pin = sc.nextInt();

                    System.out.print("Amount: ");
                    double dep = sc.nextDouble();

                    service.deposit(acc, pin, dep);
                    break;

                case 3:
                    System.out.print("Account No: ");
                    acc = sc.nextInt();

                    System.out.print("PIN: ");
                    pin = sc.nextInt();

                    System.out.print("Amount: ");
                    double wd = sc.nextDouble();

                    service.withdraw(acc, pin, wd);
                    break;

                case 4:
                    System.out.print("Account No: ");
                    acc = sc.nextInt();

                    System.out.print("PIN: ");
                    pin = sc.nextInt();

                    service.checkBalance(acc, pin);
                    break;

                case 5:
                    System.out.println("Thank you for using the system.");
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
            
        }
    }
}
