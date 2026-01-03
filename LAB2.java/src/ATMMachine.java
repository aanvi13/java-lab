public class ATMMachine {
    private int accountId;
    private double balance;

    // Constructor to set ID and initial deposit (Rs. 1000)
    public ATMMachine(int id) {
        this.accountId = id;
        this.balance = 1000.00; // Initial deposit of Rs. 1000, as required
    }

    // --- Getters ---
    public int getAccountId() {
        return accountId;
    }

    public double getBalance() {
        return balance;
    }

    // --- Operations ---
    public void deposit(double amount) {
        if (amount > 0) {
            this.balance += amount;
            System.out.println("Deposit successful. New balance: Rs." + String.format("%.2f", this.balance));
        } else {
            System.out.println("Deposit amount must be positive.");
        }
    }

    public boolean withdraw(double amount) {
        if (amount <= 0) {
            System.out.println(" Withdrawal amount must be positive.");
            return false;
        }
        if (this.balance >= amount) {
            this.balance -= amount;
            System.out.println(" Withdrawal successful. Remaining balance: Rs." + String.format("%.2f", this.balance));
            return true;
        } else {
            System.out.println("Insufficient funds. Current balance: Rs." + String.format("%.2f", this.balance));
            return false;
        }
    }
}