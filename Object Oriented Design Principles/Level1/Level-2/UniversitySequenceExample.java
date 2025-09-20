import java.util.*;

// Student class
class Student {
    private String name;
    private List<Course> courses;

    public Student(String name) {
        this.name = name;
        this.courses = new ArrayList<>();
        System.out.println("Lifeline: Student_" + name + " created");
    }

    public String getName() { return name; }

    // Message: enroll in course
    public void enrollCourse(Course course) {
        System.out.println("Message: Student_" + name + " calls enrollCourse() on Course_" + course.getTitle());
        courses.add(course);
        course.addStudent(this);
        System.out.println("--> Return: Student_" + name + " successfully enrolled in Course_" + course.getTitle());
    }

    public void viewCourses() {
        System.out.println("\nStudent_" + name + "'s Enrolled Courses:");
        for (Course c : courses) {
            System.out.println("- " + c.getTitle());
        }
    }
}

// Professor class
class Professor {
    private String name;
    private List<Course> courses;

    public Professor(String name) {
        this.name = name;
        this.courses = new ArrayList<>();
        System.out.println("Lifeline: Professor_" + name + " created");
    }

    public String getName() { return name; }

    // Message: assign professor to course
    public void assignCourse(Course course) {
        System.out.println("Message: Professor_" + name + " calls assignProfessor() on Course_" + course.getTitle());
        courses.add(course);
        course.setProfessor(this);
        System.out.println("--> Return: Professor_" + name + " successfully assigned to Course_" + course.getTitle());
    }
}

// Course class
class Course {
    private String title;
    private Professor professor;
    private List<Student> students;

    public Course(String title) {
        this.title = title;
        this.students = new ArrayList<>();
        System.out.println("Lifeline: Course_" + title + " created");
    }

    public String getTitle() { return title; }

    public void setProfessor(Professor professor) {
        this.professor = professor;
    }

    public void addStudent(Student student) {
        students.add(student);
    }

    public void showCourseDetails() {
        System.out.println("\nCourse_" + title + " Details:");
        System.out.println("Professor: " + (professor != null ? "Professor_" + professor.getName() : "Not assigned"));
        System.out.println("Enrolled Students:");
        for (Student s : students) {
            System.out.println("- Student_" + s.getName());
        }
    }
}

// Main class
public class UniversitySequenceExample {
    public static void main(String[] args) {
        // Lifelines
        Student student_Vishesh = new Student("Vishesh");
        Professor professor_Sharma = new Professor("Sharma");
        Course course_Java = new Course("Java Programming");

        // Interaction Messages
        professor_Sharma.assignCourse(course_Java);  // Message with return
        student_Vishesh.enrollCourse(course_Java);   // Message with return

        // Show final state
        course_Java.showCourseDetails();
    }
}
