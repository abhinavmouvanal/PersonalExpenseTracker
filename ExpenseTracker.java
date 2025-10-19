import java.util.ArrayList;
import java.util.Scanner;

class Expense {
    String description;
    double amount;

    Expense(String description, double amount) {
        this.description = description;
        this.amount = amount;
    }
}

public class ExpenseTracker {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Expense> expenses = new ArrayList<>();

        while (true) {
            System.out.println("\n------ Personal Expense Tracker ------");
            System.out.println("1. Add Expense");
            System.out.println("2. View All Expenses");
            System.out.println("3. Show Total");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter description: ");
                    String desc = scanner.nextLine();
                    System.out.print("Enter amount: ");
                    double amt = scanner.nextDouble();
                    expenses.add(new Expense(desc, amt));
                    System.out.println("✅ Expense added!");
                    break;

                case 2:
                    System.out.println("\nYour Expenses:");
                    for (Expense e : expenses) {
                        System.out.println("- " + e.description + ": ₹" + e.amount);
                    }
                    break;

                case 3:
                    double total = 0;
                    for (Expense e : expenses) {
                        total += e.amount;
                    }
                    System.out.println("\n💰 Total Spent: ₹" + total);
                    break;

                case 4:
                    System.out.println("👋 Exiting... Goodbye!");
                    scanner.close();
                    return;

                default:
                    System.out.println("❌ Invalid option, try again!");
            }
        }
    }
}
