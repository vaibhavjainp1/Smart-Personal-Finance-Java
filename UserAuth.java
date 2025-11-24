import java.util.Scanner;

public class UserAuth {

    public static String login() {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter Username: ");
        String username = input.nextLine();
        System.out.print("Enter Password: ");
        String password = input.nextLine();

        // Basic validation
        if (username.isEmpty() || password.isEmpty()) {
            System.out.println("Error: Fields cannot be empty.");
            return null;
        }

        // Check credentials against file
        boolean isValid = FileManager.validateUser(username, password);
        
        if (isValid) {
            System.out.println("Login Successful!");
            return username;
        } else {
            System.out.println("Invalid username or password.");
            return null;
        }
    }

    public static void register() {
        Scanner input = new Scanner(System.in);
        System.out.print("Choose a Username: ");
        String username = input.nextLine();
        
        // Check if user already exists
        if (FileManager.userExists(username)) {
            System.out.println("Error: Username already taken.");
            return;
        }

        System.out.print("Choose a Password: ");
        String password = input.nextLine();

        if (password.length() < 4) {
            System.out.println("Error: Password is too short (min 4 chars).");
            return;
        }

        // Save new user
        FileManager.saveUser(username, password);
        System.out.println("Registration successful! You can now login.");
    }
}