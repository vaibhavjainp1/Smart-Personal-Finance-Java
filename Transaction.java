// Simple POJO class to hold data
public class Transaction {
    String username;
    String type; // INCOME or EXPENSE
    double amount;
    String category;
    String date;

    public Transaction(String username, String type, double amount, String category, String date) {
        this.username = username;
        this.type = type;
        this.amount = amount;
        this.category = category;
        this.date = date;
    }

    // Converts object to CSV format for file saving
    public String toCSV() {
        return username + "," + type + "," + amount + "," + category + "," + date;
    }
}