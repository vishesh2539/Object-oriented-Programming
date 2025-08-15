// Parent class
class Employee {
    // Access modifiers
    public int employeeID;        // Accessible anywhere
    protected String department;  // Accessible within package & subclasses
    private double salary;        // Accessible only inside this class

    // Constructor
    public Employee(int employeeID, String department, double salary) {
        this.employeeID = employeeID;
        this.department = department;
        this.salary = salary;
    }

    // Method to set/update salary
    public void setSalary(double salary) {
        if (salary > 0) {
            this.salary = salary;
            System.out.println("Salary updated to ₹" + this.salary);
        } else {
            System.out.println("Invalid salary amount!");
        }
    }

    // Getter for salary
    public double getSalary() {
        return salary;
    }

    // Method to display employee details
    public void displayEmployeeDetails() {
        System.out.println("Employee ID: " + employeeID);
        System.out.println("Department: " + department);
        System.out.println("Salary: ₹" + salary);
    }
}

// Subclass
class Manager extends Employee {
    private String teamName;

    public Manager(int employeeID, String department, double salary, String teamName) {
        super(employeeID, department, salary);
        this.teamName = teamName;
    }

    // Method to display manager details
    public void displayManagerDetails() {
        // Accessing public variable directly
        System.out.println("Manager ID: " + employeeID);

        // Accessing protected variable directly
        System.out.println("Department: " + department);

        // Accessing private salary via getter
        System.out.println("Salary: ₹" + getSalary());

        System.out.println("Team Name: " + teamName);
    }
}

public class EmployeeRecordsTest {
    public static void main(String[] args) {
        // Create Employee object
        Employee emp1 = new Employee(101, "Finance", 45000);
        System.out.println("=== Employee Details ===");
        emp1.displayEmployeeDetails();

        // Update salary
        emp1.setSalary(50000);

        // Create Manager object
        Manager mgr1 = new Manager(201, "IT", 75000, "Development Team");
        System.out.println("\n=== Manager Details ===");
        mgr1.displayManagerDetails();

        // Update manager salary
        mgr1.setSalary(80000);
        System.out.println("\nAfter Salary Update:");
        mgr1.displayManagerDetails();
    }
}
