import java.util.ArrayList;
import java.util.Scanner;

class Transaction {
    String description;
    double amount;
    String type;

    public Transaction(String description, double amount, String type) {
        this.description = description;
        this.amount = amount;
        this.type = type;
    }
}

public class TransactionTracker {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Transaction> history = new ArrayList<>();
        double currentBalance = 0.0;
        
        System.out.println("=== TEEN FINANCE TRACKER ===");

        while (true) {
            System.out.println("\nCurrent Balance: ₹" + currentBalance);
            System.out.println("1. Add Income");
            System.out.println("2. Add Expense");
            System.out.println("3. View History");
            System.out.println("4. Exit");
            System.out.print("Choose an option (1-4): ");
            
            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 1 || choice == 2) {
                System.out.print("Enter description: ");
                String desc = scanner.nextLine();
                
                System.out.print("Enter amount in ₹: ");
                double amt = scanner.nextDouble();

                if (choice == 1) {
                    currentBalance += amt;
                    history.add(new Transaction(desc, amt, "Income"));
                    System.out.println("Income added!");
                } else {
                    currentBalance -= amt;
                    history.add(new Transaction(desc, amt, "Expense"));
                    System.out.println("Expense recorded!");
                }

            } else if (choice == 3) {
                System.out.println("\n--- History ---");
                if (history.isEmpty()) {
                    System.out.println("No transactions yet.");
                } else {
                    for (Transaction t : history) {
                        System.out.println("[" + t.type + "] " + t.description + ": ₹" + t.amount);
                    }
                }
                System.out.println("---------------");

            } else if (choice == 4) {
                System.out.println("Goodbye!");
                break;
            } else {
                System.out.println("Invalid option!");
            }
        }
        scanner.close();
    }
                  }
