import java.util.ArrayList;
import java.util.Scanner;

// 1. Custom Exception (Shows you understand Exception Handling)
class InsufficientBalanceException extends Exception {
    public InsufficientBalanceException(String message) {
        super(message);
    }
}

// 2. BankAccount Class (Shows Encapsulation - private data + public methods)
class BankAccount {
    private String accountHolder;
    private double balance;
    private ArrayList<String> transactions; // Collections (Dynamic Array)

    public BankAccount(String accountHolder, double initialDeposit) {
        this.accountHolder = accountHolder;
        this.balance = initialDeposit;
        this.transactions = new ArrayList<>();
        transactions.add("Account opened with balance: Rs. " + initialDeposit);
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid deposit amount.");
            return;
        }
        balance += amount;
        transactions.add("Deposited: +Rs. " + amount + " | Balance: Rs. " + balance);
        System.out.println("Deposited Rs. " + amount + " successfully.");
    }

    public void withdraw(double amount) throws InsufficientBalanceException {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount.");
            return;
        }
        if (amount > balance) {
            throw new InsufficientBalanceException("Insufficient balance! Current balance: Rs. " + balance);
        }
        balance -= amount;
        transactions.add("Withdrawn: -Rs. " + amount + " | Balance: Rs. " + balance);
        System.out.println("Withdrawn Rs. " + amount + " successfully.");
    }

    public void showMiniStatement() {
        System.out.println("\n--- Mini Statement for " + accountHolder + " ---");
        for (String t : transactions) {
            System.out.println(t);
        }
        System.out.println("Current Balance: Rs. " + balance);
    }
}

// 3. Main Menu Class
public class MiniBankApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Account Holder Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Initial Deposit: ");
        double initial = sc.nextDouble();

        BankAccount account = new BankAccount(name, initial);

        while (true) {
            System.out.println("\n1. Deposit  2. Withdraw  3. Mini Statement  4. Exit");
            System.out.print("Choose option: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter amount to deposit: ");
                    account.deposit(sc.nextDouble());
                    break;
                case 2:
                    System.out.print("Enter amount to withdraw: ");
                    try {
                        account.withdraw(sc.nextDouble());
                    } catch (InsufficientBalanceException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
                case 3:
                    account.showMiniStatement();
                    break;
                case 4:
                    System.out.println("Thank you for banking with us!");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}