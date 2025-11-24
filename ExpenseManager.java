import java.util.Scanner;
import java.util.List;
import java.time.LocalDate;

public class ExpenseManager {

    // Adds a new transaction (Income or Expense)
    public static void addTransaction(String user, String type) {
        Scanner input = new Scanner(System.in);
        try {
            System.out.print("Enter Amount: ");
            double amount = Double.parseDouble(input.nextLine());
            
            System.out.print("Enter Category (e.g., Food, Salary, Rent): ");
            String category = input.nextLine();
            
            String date = LocalDate.now().toString(); // Auto-generate today's date

            Transaction t = new Transaction(user, type, amount, category, date);
            FileManager.saveTransaction(t);
            
            System.out.println(type + " added successfully.");
        } catch (NumberFormatException e) {
            System.out.println("Error: Invalid amount. Please enter numbers only.");
        }
    }

    // Displays all past transactions for the user
    public static void viewHistory(String user) {
        List<Transaction> list = FileManager.loadTransactions(user);
        
        if (list.isEmpty()) {
            System.out.println("No records found.");
            return;
        }

        System.out.println("\n--- Transaction History ---");
        // Simple formatting
        System.out.printf("%-10s %-10s %-15s %-10s\n", "Type", "Amount", "Category", "Date");
        System.out.println("------------------------------------------------");
        
        for (Transaction t : list) {
            System.out.printf("%-10s $%-9.2f %-15s %-10s\n", t.type, t.amount, t.category, t.date);
        }
    }

    // Generates a simple summary report
    public static void generateReport(String user) {
        List<Transaction> list = FileManager.loadTransactions(user);
        
        double totalIncome = 0;
        double totalExpense = 0;

        for (Transaction t : list) {
            if (t.type.equalsIgnoreCase("INCOME")) {
                totalIncome += t.amount;
            } else if (t.type.equalsIgnoreCase("EXPENSE")) {
                totalExpense += t.amount;
            }
        }

        double savings = totalIncome - totalExpense;

        System.out.println("\n--- Financial Report ---");
        System.out.println("Total Income:   $" + totalIncome);
        System.out.println("Total Expenses: $" + totalExpense);
        System.out.println("Net Savings:    $" + savings);
        
        if (savings < 0) {
            System.out.println("Warning: You are spending more than you earn!");
        } else {
            System.out.println("Status: Good job on saving!");
        }
    }
}