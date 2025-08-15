class Student {
    // Access modifiers
    public int rollNumber;       // Can be accessed anywhere
    protected String name;       // Accessible within package & subclasses
    private double CGPA;         // Accessible only inside this class

    // Constructor
    public Student(int rollNumber, String name, double CGPA) {
        this.rollNumber = rollNumber;
        this.name = name;
        this.CGPA = CGPA;
    }

    // Getter for CGPA
    public double getCGPA() {
        return CGPA;
    }

    // Setter for CGPA
    public void setCGPA(double CGPA) {
        if (CGPA >= 0.0 && CGPA <= 10.0) {
            this.CGPA = CGPA;
        } else {
            System.out.println("Invalid CGPA! Must be between 0.0 and 10.0");
        }
    }

    // Method to display details
    public void displayStudentDetails() {
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Name: " + name);
        System.out.println("CGPA: " + CGPA);
    }
}

public class UniversityManagementTest {
    public static void main(String[] args) {
        // Creating Student object
        Student s1 = new Student(101, "Rohit Kumar", 8.5);

        // Displaying details
        System.out.println("=== Student Details ===");
        s1.displayStudentDetails();

        // Accessing public variable directly
        s1.rollNumber = 102;

        // Accessing protected variable directly (same package)
        s1.name = "Priya Sharma";

        // Updating CGPA using setter
        s1.setCGPA(9.2);

        System.out.println("\n=== Updated Student Details ===");
        s1.displayStudentDetails();

        // Trying to set invalid CGPA
        s1.setCGPA(12.0); // Will show error message
    }
}
