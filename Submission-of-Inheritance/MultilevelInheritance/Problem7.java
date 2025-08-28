// Base class
class Course {
    String courseName;
    int duration; // in weeks

    Course(String courseName, int duration) {
        this.courseName = courseName;
        this.duration = duration;
    }

    void displayDetails() {
        System.out.println("Course Name: " + courseName);
        System.out.println("Duration: " + duration + " weeks");
    }
}

// Subclass: OnlineCourse
class OnlineCourse extends Course {
    String platform;
    boolean isRecorded;

    OnlineCourse(String courseName, int duration, String platform, boolean isRecorded) {
        super(courseName, duration);
        this.platform = platform;
        this.isRecorded = isRecorded;
    }

    @Override
    void displayDetails() {
        super.displayDetails();
        System.out.println("Platform: " + platform);
        System.out.println("Recorded: " + (isRecorded ? "Yes" : "No"));
    }
}

// Subclass: PaidOnlineCourse
class PaidOnlineCourse extends OnlineCourse {
    double fee;
    double discount; // percentage

    PaidOnlineCourse(String courseName, int duration, String platform, boolean isRecorded, double fee, double discount) {
        super(courseName, duration, platform, isRecorded);
        this.fee = fee;
        this.discount = discount;
    }

    double calculateFinalFee() {
        return fee - (fee * discount / 100);
    }

    @Override
    void displayDetails() {
        super.displayDetails();
        System.out.println("Fee: $" + fee);
        System.out.println("Discount: " + discount + "%");
        System.out.println("Final Fee after Discount: $" + calculateFinalFee());
    }
}

// Main class
public class Problem7 {
    public static void main(String[] args) {
        Course c1 = new Course("Core Java", 6);
        OnlineCourse c2 = new OnlineCourse("Data Structures", 8, "Udemy", true);
        PaidOnlineCourse c3 = new PaidOnlineCourse("Spring Boot", 10, "Coursera", true, 200.0, 20.0);

        System.out.println("----- Basic Course -----");
        c1.displayDetails();
        System.out.println();

        System.out.println("----- Online Course -----");
        c2.displayDetails();
        System.out.println();

        System.out.println("----- Paid Online Course -----");
        c3.displayDetails();
    }
}
