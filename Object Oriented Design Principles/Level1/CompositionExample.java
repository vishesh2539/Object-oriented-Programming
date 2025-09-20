import java.util.ArrayList;

// Employee class
class Employee {
    private String name;
    private String role;

    public Employee(String name, String role) {
        this.name = name;
        this.role = role;
    }

    public void showEmployee() {
        System.out.println("Employee: " + name + " | Role: " + role);
    }
}

// Department class (Part of Company)
class Department {
    private String deptName;
    private ArrayList<Employee> employees;

    public Department(String deptName) {
        this.deptName = deptName;
        this.employees = new ArrayList<>();
    }

    public void addEmployee(String name, String role) {
        employees.add(new Employee(name, role));
    }

    public void showDepartment() {
        System.out.println("\nDepartment: " + deptName);
        for (Employee e : employees) {
            e.showEmployee();
        }
    }
}

// Company class (Composed of Departments)
class Company {
    private String companyName;
    private ArrayList<Department> departments;

    public Company(String companyName) {
        this.companyName = companyName;
        this.departments = new ArrayList<>();
    }

    public void addDepartment(Department dept) {
        departments.add(dept);
    }

    public void showCompany() {
        System.out.println("\nCompany: " + companyName + " has departments:");
        for (Department d : departments) {
            d.showDepartment();
        }
    }

    // Simulate delete company (Composition: delete everything inside)
    public void deleteCompany() {
        System.out.println("\nDeleting company: " + companyName);
        departments.clear(); // deletes all departments & employees
    }
}

// Main class
public class CompositionExample {
    public static void main(String[] args) {
        // Create company
        Company c1 = new Company("TechSoft Pvt Ltd");

        // Create departments
        Department d1 = new Department("IT");
        Department d2 = new Department("HR");

        // Add employees
        d1.addEmployee("Aman", "Software Engineer");
        d1.addEmployee("Riya", "System Analyst");

        d2.addEmployee("Vishal", "HR Manager");
        d2.addEmployee("Neha", "Recruiter");

        // Add departments to company
        c1.addDepartment(d1);
        c1.addDepartment(d2);

        // Show company structure
        c1.showCompany();

        // Delete company (composition destroys everything inside)
        c1.deleteCompany();

        // Try to show company again (no departments now)
        c1.showCompany();
    }
}
