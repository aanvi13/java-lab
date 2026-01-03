import java.util.Scanner;

public class ATMApp {

    // Helper function to find the account object based on ID in the array
    private static ATMMachine findAccount(ATMMachine[] accounts, int id) {
        for (ATMMachine account : accounts) {
            // Check for null and match the ID
            if (account != null && account.getAccountId() == id) {
                return account;
            }
        }
        return null; // Account not found
    }

    public static void main(String[] args) {
        // Create an array of ATMMachine of size 5
        ATMMachine[] accounts = new ATMMachine[5];

        // Instantiate and initialize each element with unique IDs
        accounts[0] = new ATMMachine(1001); // Initial balance: Rs. 1000.00
        accounts[1] = new ATMMachine(2002);
        accounts[2] = new ATMMachine(3003);
        accounts[3] = new ATMMachine(4004);
        accounts[4] = new ATMMachine(5005);

        System.out.println("ATM System Initialized with 5 accounts (e.g., ID 1001, 2002).");

        // Use try-with-resources for Scanner
        try (Scanner scanner = new Scanner(System.in)) {
            ATMMachine currentAccount = null;

            while (true) {
                // --- LOGIN/ACCOUNT SELECTION ---
                if (currentAccount == null) {
                    System.out.print("\nEnter Account ID: ");
                    if (!scanner.hasNextInt()) {
                        System.out.println("Invalid ID format. Exiting ATM.");
                        break;
                    }
                    int inputId = scanner.nextInt();
                    currentAccount = findAccount(accounts, inputId);

                    if (currentAccount == null) {
                        System.out.println("Error: Account ID " + inputId + " not found in the system.");
                    } else {
                        System.out.println("Access Granted for Account ID: " + currentAccount.getAccountId());
                    }
                    scanner.nextLine(); // Consume newline
                    continue; // Restart the loop to show the main menu
                }

                // --- MAIN OPERATION MENU ---
                System.out.println("\n--- Menu for Account " + currentAccount.getAccountId() + " ---");
                System.out.println("1. Deposit");
                System.out.println("2. Withdraw");
                System.out.println("3. Check Balance");
                System.out.println("4. Enter another account");
                System.out.println("5. Exit");
                System.out.print("Enter choice (1-5): ");

                int choice = scanner.nextInt();
                double amount;

                switch (choice) {
                    case 1: // Deposit
                        System.out.print("Enter deposit amount: Rs.");
                        amount = scanner.nextDouble();
                        currentAccount.deposit(amount);
                        break;
                    case 2: // Withdraw
                        System.out.print("Enter withdrawal amount: Rs.");
                        amount = scanner.nextDouble();
                        currentAccount.withdraw(amount);
                        break;
                    case 3: // Check Balance
                        System.out.println("Current Balance: Rs." + String.format("%.2f", currentAccount.getBalance()));
                        break;
                    case 4: // Enter another account (Log out)
                        currentAccount = null;
                        System.out.println("Logging out. Ready for next account ID.");
                        break;
                    case 5: // Exit
                        System.out.println("Thank you for using the ATM. Goodbye!");
                        return;
                    default:
                        System.out.println("Invalid option. Please try again.");
                }
                scanner.nextLine(); // Consume newline after reading number input
            }
        } catch (java.util.InputMismatchException e) {
            System.err.println("Input Error: Please enter a valid number for the choice or amount.");
        }
    }
}
