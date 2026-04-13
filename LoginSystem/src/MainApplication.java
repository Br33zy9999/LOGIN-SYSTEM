import java.util.Scanner;

/**
 * Main application class for the Registration and Login System.
 * Provides a console-based interface for user registration and login.
 */
public class MainApplication {
    
    private static Scanner scanner = new Scanner(System.in);
    private static Login currentUser = null;
    
    public static void main(String[] args) {
        System.out.println("=".repeat(50));
        System.out.println("   REGISTRATION AND LOGIN SYSTEM");
        System.out.println("=".repeat(50));
        
        boolean running = true;
        
        while (running) {
            System.out.println("\n--- Main Menu ---");
            System.out.println("1. Register New Account");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");
            
            int choice = getIntInput();
            
            switch (choice) {
                case 1:
                    register();
                    break;
                case 2:
                    login();
                    break;
                case 3:
                    System.out.println("Thank you for using the system. Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
        
        scanner.close();
    }
    
    private static void register() {
        System.out.println("\n--- User Registration ---");
        
        System.out.print("Enter username (max 5 chars, must contain '_'): ");
        String username = scanner.nextLine();
        
        System.out.print("Enter password (min 8 chars, 1 capital, 1 number, 1 special char): ");
        String password = scanner.nextLine();
        
        System.out.print("Enter first name: ");
        String firstName = scanner.nextLine();
        
        System.out.print("Enter last name: ");
        String lastName = scanner.nextLine();
        
        System.out.print("Enter cell phone number (e.g., +27831234567): ");
        String phoneNumber = scanner.nextLine();
        
        currentUser = new Login(username, password, firstName, lastName, phoneNumber);
        String registrationResult = currentUser.registerUser();
        
        System.out.println("\n" + registrationResult);
        
        if (registrationResult.equals("User successfully registered!")) {
            System.out.println("You can now login with your credentials.");
        } else {
            currentUser = null;
        }
    }
    
    private static void login() {
        if (currentUser == null) {
            System.out.println("\n--- Login ---");
            System.out.print("Enter username: ");
            String username = scanner.nextLine();
            
            System.out.print("Enter password: ");
            String password = scanner.nextLine();
            
            // For demo, we need a registered user. In a real app, you'd load from storage.
            System.out.println("No user registered. Please register first.");
            System.out.println("Redirecting to registration...");
            register();
        } else {
            System.out.println("\n--- Login ---");
            System.out.print("Enter username: ");
            String username = scanner.nextLine();
            
            System.out.print("Enter password: ");
            String password = scanner.nextLine();
            
            String loginStatus = currentUser.returnLoginStatus(username, password);
            System.out.println("\n" + loginStatus);
        }
    }
    
    private static int getIntInput() {
        while (true) {
            try {
                int input = Integer.parseInt(scanner.nextLine());
                return input;
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a number: ");
            }
        }
    }
}