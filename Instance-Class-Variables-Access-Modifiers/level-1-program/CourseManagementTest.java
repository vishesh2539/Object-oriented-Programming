class Course {
    // Instance variables
    String courseName;
    int duration; // in months
    double fee;

    // Class variable (shared among all courses)
    static String instituteName = "Tech Academy";

    // Constructor
    public Course(String courseName, int duration, double fee) {
        this.courseName = courseName;
        this.duration = duration;
        this.fee = fee;
    }

    // Instance method to display course details
    public void displayCourseDetails() {
        System.out.println("Institute Name: " + instituteName);
        System.out.println("Course Name: " + courseName);
        System.out.println("Duration: " + duration + " months");
        System.out.println("Fee: ₹" + fee);
    }

    // Class method to update institute name
    public static void updateInstituteName(String newName) {
        instituteName = newName;
        System.out.println("Institute name updated to: " + instituteName);
    }
}

public class CourseManagementTest {
    public static void main(String[] args) {
        // Creating courses
        Course c1 = new Course("Java Programming", 6, 15000);
        Course c2 = new Course("Web Development", 4, 12000);

        // Displaying course details before update
        System.out.println("=== Before Updating Institute Name ===");
        c1.displayCourseDetails();
        System.out.println();
        c2.displayCourseDetails();

        // Updating the institute name
        System.out.println("\n=== Updating Institute Name ===");
        Course.updateInstituteName("SkillUp Academy");

        // Displaying course details after update
        System.out.println("\n=== After Updating Institute Name ===");
        c1.displayCourseDetails();
        System.out.println();
        c2.displayCourseDetails();
    }
}
