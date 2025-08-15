// Parent class
class BankAccount {
    // Access modifiers
    public String accountNumber;    // Accessible anywhere
    protected String accountHolder; // Accessible within package & subclasses
    private double balance;         // Accessible only inside this class

    // Constructor
    public BankAccount(String accountNumber, String accountHolder, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    // Getter for balance
    public double getBalance() {
        return balance;
    }

    // Setter for balance (deposit)
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited ₹" + amount + ". New Balance: ₹" + balance);
        } else {
            System.out.println("Deposit amount must be positive!");
        }
    }

    // Method to withdraw
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrew ₹" + amount + ". New Balance: ₹" + balance);
        } else {
            System.out.println("Invalid withdrawal amount or insufficient funds!");
        }
    }

    // Method to display account details
    public void displayAccountDetails() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Balance: ₹" + balance);
    }
}

// Subclass
class SavingsAccount extends BankAccount {
    private double interestRate;

    public SavingsAccount(String accountNumber, String accountHolder, double balance, double interestRate) {
        super(accountNumber, accountHolder, balance);
        this.interestRate = interestRate;
    }

    public void displaySavingsDetails() {
        // Accessing public variable directly
        System.out.println("Savings Account Number: " + accountNumber);

        // Accessing protected variable directly
        System.out.println("Savings Account Holder: " + accountHolder);

        // Cannot directly access 'balance' because it's private in BankAccount
        System.out.println("Savings Account Balance: ₹" + getBalance());

        System.out.println("Interest Rate: " + interestRate + "%");
    }
}

public class BankAccountTest {
    public static void main(String[] args) {
        // Create a BankAccount object
        BankAccount acc1 = new BankAccount("1234567890", "Amit Sharma", 5000);
        System.out.println("=== Bank Account Details ===");
        acc1.displayAccountDetails();

        // Deposit and withdraw
        acc1.deposit(2000);
        acc1.withdraw(1500);

        // Create a SavingsAccount object
        SavingsAccount savAcc = new SavingsAccount("9876543210", "Priya Verma", 10000, 4.5);
        System.out.println("\n=== Savings Account Details ===");
        savAcc.displaySavingsDetails();

        // Deposit into savings account
        savAcc.deposit(3000);
    }
}
 