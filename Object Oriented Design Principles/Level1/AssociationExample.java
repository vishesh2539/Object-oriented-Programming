import java.util.ArrayList;

// Account class
class Account {
    private int accountNumber;
    private double balance;
    private Bank bank; // Associated with Bank

    public Account(int accountNumber, Bank bank) {
        this.accountNumber = accountNumber;
        this.balance = 0.0; // new account with 0 balance
        this.bank = bank;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        balance += amount;
    }

    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
        } else {
            System.out.println("Insufficient balance!");
        }
    }

    public Bank getBank() {
        return bank;
    }
}

// Customer class
class Customer {
    private String name;
    private ArrayList<Account> accounts; // Multiple accounts

    public Customer(String name) {
        this.name = name;
        this.accounts = new ArrayList<>();
    }

    // Add account
    public void addAccount(Account account) {
        accounts.add(account);
    }

    // View balance of all accounts
    public void viewBalance() {
        System.out.println("\nCustomer: " + name + " has accounts:");
        for (Account acc : accounts) {
            System.out.println("Account No: " + acc.getAccountNumber() +
                               " | Bank: " + acc.getBank().getBankName() +
                               " | Balance: " + acc.getBalance());
        }
    }

    public String getName() {
        return name;
    }
}

// Bank class
class Bank {
    private String bankName;
    private ArrayList<Customer> customers;

    public Bank(String bankName) {
        this.bankName = bankName;
        this.customers = new ArrayList<>();
    }

    public String getBankName() {
        return bankName;
    }

    // Open account for customer
    public void openAccount(Customer customer, int accountNumber) {
        Account newAccount = new Account(accountNumber, this);
        customer.addAccount(newAccount);

        if (!customers.contains(customer)) {
            customers.add(customer);
        }

        System.out.println("Account " + accountNumber + " opened for " + customer.getName() +
                           " in " + bankName);
    }
}

// Main class
public class AssociationExample {
    public static void main(String[] args) {
        // Banks
        Bank sbi = new Bank("SBI");
        Bank hdfc = new Bank("HDFC");

        // Customers
        Customer c1 = new Customer("Aman");
        Customer c2 = new Customer("Riya");

        // Open accounts
        sbi.openAccount(c1, 101);
        sbi.openAccount(c1, 102);
        hdfc.openAccount(c2, 201);

        // Deposit money
        c1.viewBalance();
        c2.viewBalance();
    }
}
