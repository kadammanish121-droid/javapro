
import model.*;
import service.BankingService;
import threads.TransactionThread;
import exceptions.InsufficientBalanceException;

public class Main {

    public static void main(String[] args) {

        User user = new User(
            1, "Manish", "manish@gmail.com", "1234"
        );

        System.out.println("===== SECUREBANK =====");

        if (user.validateLogin("manish@gmail.com", "1234")) {
            System.out.println("Login Successful!");
        } else {
            System.out.println("Invalid Login!");
            return;
        }

        user.displayUser();

        BankAccount savings =
            new SavingsAccount(1001, "Manish", 10000);

        BankAccount current =
            new CurrentAccount(1002, "Rahul", 20000);

        BankingService service = new BankingService();

        System.out.println("\n--- DEPOSIT ---");
        service.deposit(savings, 2000);

        System.out.println("\n--- WITHDRAWAL ---");
        try {
            service.withdraw(savings, 1000);
        } catch (InsufficientBalanceException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("\n--- MONEY TRANSFER ---");
        try {
            service.transfer(savings, current, 2000);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        System.out.println("\n--- ACCOUNT BALANCE ---");
        service.showBalance(savings);
        service.showBalance(current);

        System.out.println("\n--- INTEREST DETAILS ---");
        savings.calculateInterest();
        current.calculateInterest();

        System.out.println("\n--- MULTITHREADING ---");

        TransactionThread t1 =
            new TransactionThread(service, savings, 6000);

        TransactionThread t2 =
            new TransactionThread(service, savings, 6000);

        t1.setName("Customer Thread 1");
        t2.setName("Customer Thread 2");

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Main thread interrupted.");
        }

        System.out.println("\n--- FINAL BALANCE ---");
        service.showBalance(savings);

        System.out.println("\n===== PROGRAM ENDED =====");
    }
}
