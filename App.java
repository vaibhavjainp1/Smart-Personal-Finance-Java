import java.util.Scanner;

public class App {
    // Global scanner for input to avoid opening multiple streams
    public static final Scanner input = new Scanner(System.in);
    private static String loggedInUser = null;

    public static void main(String[] args) {
        System.out.println("=========================================");
        System.out.println("   Welcome to Smart Personal Finance");
        System.out.println("=========================================");

        boolean running = true;
        
        // Initial setup checks
        FileManager.checkFiles();

        while (running) {
            if (loggedInUser == null) {
                // Show Login/Register Menu
                System.out.println("\n1. Login");
                System.out.println("2. Register New User");
                System.out.println("3. Exit");
                System.out.print("Choose an option: ");
                
                String choice = input.nextLine();

                switch (choice) {
                    case "1":
                        loggedInUser = UserAuth.login();
                        break;
                    case "2":
                        UserAuth.register();
                        break;
                    case "3":
                        System.out.println("Goodbye!");
                        running = false;
                        break;
                    default:
                        System.out.println("Invalid option. Please try again.");
                }
            } else {
                // Show Main Dashboard
                System.out.println("\n--- Dashboard: " + loggedInUser + " ---");
                System.out.println("1. Add Income");
                System.out.println("2. Add Expense");
                System.out.println("3. View History");
                System.out.println("4. View Financial Report");
                System.out.println("5. Logout");
                System.out.print("Select action: ");

                String choice = input.nextLine();

                switch (choice) {
                    case "1":
                        ExpenseManager.addTransaction(loggedInUser, "INCOME");
                        break;
                    case "2":
                        ExpenseManager.addTransaction(loggedInUser, "EXPENSE");
                        break;
                    case "3":
                        ExpenseManager.viewHistory(loggedInUser);
                        break;
                    case "4":
                        ExpenseManager.generateReport(loggedInUser);
                        break;
                    case "5":
                        loggedInUser = null;
                        System.out.println("Logged out successfully.");
                        break;
                    default:
                        System.out.println("Invalid selection.");
                }
            }
        }
        input.close();
    }
}