import java.util.*;

// Student Class
class Student {
    private String name;
    private List<Course> courses;

    public Student(String name) {
        this.name = name;
        this.courses = new ArrayList<>();
    }

    public String getName() { return name; }

    // Student enrolls in a course
    public void enrollCourse(Course course) {
        courses.add(course);
        course.addStudent(this);
        System.out.println(name + " enrolled in " + course.getTitle());
    }

    public void viewCourses() {
        System.out.println("\nCourses of Student " + name + ":");
        for (Course c : courses) {
            System.out.println("- " + c.getTitle());
        }
    }
}

// Professor Class
class Professor {
    private String name;
    private List<Course> courses;

    public Professor(String name) {
        this.name = name;
        this.courses = new ArrayList<>();
    }

    public String getName() { return name; }

    // Assign professor to a course
    public void assignCourse(Course course) {
        courses.add(course);
        course.setProfessor(this);
        System.out.println("Professor " + name + " assigned to " + course.getTitle());
    }

    public void viewCourses() {
        System.out.println("\nCourses taught by Professor " + name + ":");
        for (Course c : courses) {
            System.out.println("- " + c.getTitle());
        }
    }
}

// Course Class
class Course {
    private String title;
    private Professor professor;
    private List<Student> students;

    public Course(String title) {
        this.title = title;
        this.students = new ArrayList<>();
    }

    public String getTitle() { return title; }

    public void setProfessor(Professor professor) {
        this.professor = professor;
    }

    public void addStudent(Student student) {
        students.add(student);
    }

    public void showDetails() {
        System.out.println("\nCourse: " + title);
        System.out.println("Professor: " + (professor != null ? professor.getName() : "Not assigned"));
        System.out.println("Enrolled Students:");
        for (Student s : students) {
            System.out.println("- " + s.getName());
        }
    }
}

// University Class (Aggregation of Students & Courses)
class University {
    private String name;
    private List<Student> students;
    private List<Course> courses;
    private List<Professor> professors;

    public University(String name) {
        this.name = name;
        this.students = new ArrayList<>();
        this.courses = new ArrayList<>();
        this.professors = new ArrayList<>();
    }

    public void addStudent(Student student) {
        students.add(student);
    }

    public void addCourse(Course course) {
        courses.add(course);
    }

    public void addProfessor(Professor professor) {
        professors.add(professor);
    }

    public void showUniversityDetails() {
        System.out.println("\nUniversity: " + name);
        System.out.println("Students: " + students.size());
        System.out.println("Courses: " + courses.size());
        System.out.println("Professors: " + professors.size());
    }
}

// Main Class
public class UniversityManagementSystem {
    public static void main(String[] args) {
        // Create University
        University uni = new University("Tech University");

        // Create Students
        Student s1 = new Student("Vishesh");
        Student s2 = new Student("Anita");

        // Create Professors
        Professor p1 = new Professor("Dr. Sharma");
        Professor p2 = new Professor("Dr. Mehta");

        // Create Courses
        Course c1 = new Course("Java Programming");
        Course c2 = new Course("Data Structures");

        // Aggregation - Add to University
        uni.addStudent(s1);
        uni.addStudent(s2);
        uni.addProfessor(p1);
        uni.addProfessor(p2);
        uni.addCourse(c1);
        uni.addCourse(c2);

        // Assign Professors
        p1.assignCourse(c1);
        p2.assignCourse(c2);

        // Enroll Students
        s1.enrollCourse(c1);
        s1.enrollCourse(c2);
        s2.enrollCourse(c2);

        // Show Course Details
        c1.showDetails();
        c2.showDetails();

        // Show University Summary
        uni.showUniversityDetails();
    }
}
