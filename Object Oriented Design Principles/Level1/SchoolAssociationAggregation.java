import java.util.ArrayList;

// Course class
class Course {
    private String courseName;
    private ArrayList<Student> students; // Many students per course

    public Course(String courseName) {
        this.courseName = courseName;
        this.students = new ArrayList<>();
    }

    public String getCourseName() {
        return courseName;
    }

    // Enroll student into this course
    public void enrollStudent(Student student) {
        if (!students.contains(student)) {
            students.add(student);
            student.addCourse(this); // maintain bidirectional association
        }
    }

    // Show all students in this course
    public void showStudents() {
        System.out.println("\nCourse: " + courseName + " has students:");
        for (Student s : students) {
            System.out.println("- " + s.getName());
        }
    }
}

// Student class
class Student {
    private String name;
    private ArrayList<Course> courses; // Many courses per student

    public Student(String name) {
        this.name = name;
        this.courses = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    // Add course internally (for association)
    public void addCourse(Course course) {
        if (!courses.contains(course)) {
            courses.add(course);
        }
    }

    // View all courses of this student
    public void viewCourses() {
        System.out.println("\nStudent: " + name + " is enrolled in courses:");
        for (Course c : courses) {
            System.out.println("- " + c.getCourseName());
        }
    }
}

// School class (Aggregation with Student)
class School {
    private String schoolName;
    private ArrayList<Student> students;

    public School(String schoolName) {
        this.schoolName = schoolName;
        this.students = new ArrayList<>();
    }

    // Add student to school (Aggregation)
    public void addStudent(Student student) {
        students.add(student);
    }

    // Show all students in the school
    public void showStudents() {
        System.out.println("\nSchool: " + schoolName + " has students:");
        for (Student s : students) {
            System.out.println("- " + s.getName());
        }
    }
}

// Main class
public class SchoolAssociationAggregation {
    public static void main(String[] args) {
        // Create a school
        School school = new School("Green Valley High School");

        // Create students
        Student s1 = new Student("Aman");
        Student s2 = new Student("Riya");
        Student s3 = new Student("Vishal");

        // Add students to school (Aggregation)
        school.addStudent(s1);
        school.addStudent(s2);
        school.addStudent(s3);

        // Create courses
        Course math = new Course("Mathematics");
        Course science = new Course("Science");
        Course english = new Course("English");

        // Enroll students in courses (Association Many-to-Many)
        math.enrollStudent(s1);
        math.enrollStudent(s2);

        science.enrollStudent(s1);
        science.enrollStudent(s3);

        english.enrollStudent(s2);

        // Show school students
        school.showStudents();

        // Show each student’s courses
        s1.viewCourses();
        s2.viewCourses();
        s3.viewCourses();

        // Show each course’s enrolled students
        math.showStudents();
        science.showStudents();
        english.showStudents();
    }
}
