class Student {
    private static String universityName = "RGPV University"; // Static variable shared across all students
    private static int totalStudents = 0;                      // Static counter for total students
    private final int rollNumber;                              // Final variable (unique per student)
    private String name;
    private String grade;

    // Constructor using 'this'
    public Student(int rollNumber, String name, String grade) {
        this.rollNumber = rollNumber;
        this.name = name;
        this.grade = grade;
        totalStudents++; // Increment student count
    }

    // Display student details
    public void displayStudentDetails() {
        if (this instanceof Student) { // Using instanceof
            System.out.println("University: " + universityName);
            System.out.println("Roll Number: " + rollNumber);
            System.out.println("Name: " + name);
            System.out.println("Grade: " + grade);
            System.out.println("----------------------------");
        }
    }

    // Static method
    public static void displayTotalStudents() {
        System.out.println("Total Students Enrolled: " + totalStudents);
    }
}

// Main class
public class UniversityManagement {
    public static void main(String[] args) {
        Student stu1 = new Student(101, "Aman", "A");
        Student stu2 = new Student(102, "Adarsh", "B");
        Student stu3 = new Student(103, "Priya", "A+");

        // Display details
        stu1.displayStudentDetails();
        stu2.displayStudentDetails();
        stu3.displayStudentDetails();

        // Display total students
        Student.displayTotalStudents();
    }
}
