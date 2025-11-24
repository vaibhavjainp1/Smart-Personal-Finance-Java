import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileManager {
    private static final String USER_FILE = "users.txt";
    private static final String DATA_FILE = "transactions.txt";

    // Create files if they don't exist
    public static void checkFiles() {
        try {
            File uFile = new File(USER_FILE);
            File dFile = new File(DATA_FILE);
            if (!uFile.exists()) uFile.createNewFile();
            if (!dFile.exists()) dFile.createNewFile();
        } catch (IOException e) {
            System.out.println("Error initializing files: " + e.getMessage());
        }
    }

    // Save a user to users.txt
    public static void saveUser(String username, String password) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(USER_FILE, true))) {
            bw.write(username + "," + password);
            bw.newLine();
        } catch (IOException e) {
            System.out.println("Error saving user.");
        }
    }

    // Check if user exists
    public static boolean userExists(String username) {
        try (BufferedReader br = new BufferedReader(new FileReader(USER_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length > 0 && parts[0].equals(username)) {
                    return true;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return false;
    }

    // Validate login
    public static boolean validateUser(String username, String password) {
        try (BufferedReader br = new BufferedReader(new FileReader(USER_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 2) {
                    if (parts[0].equals(username) && parts[1].equals(password)) {
                        return true;
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading user file.");
        }
        return false;
    }

    // Save transaction to file
    public static void saveTransaction(Transaction t) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(DATA_FILE, true))) {
            bw.write(t.toCSV());
            bw.newLine();
        } catch (IOException e) {
            System.out.println("Error saving data.");
        }
    }

    // Load transactions for a specific user
    public static List<Transaction> loadTransactions(String username) {
        List<Transaction> list = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(DATA_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 5 && parts[0].equals(username)) {
                    // Reconstruct object from CSV
                    String type = parts[1];
                    double amount = Double.parseDouble(parts[2]);
                    String category = parts[3];
                    String date = parts[4];
                    list.add(new Transaction(username, type, amount, category, date));
                }
            }
        } catch (Exception e) {
            System.out.println("Error loading transactions.");
        }
        return list;
    }
}