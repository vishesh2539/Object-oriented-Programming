import java.util.ArrayList;

// Faculty class (Aggregation: exists independently)
class Faculty {
    private String name;
    private String subject;

    public Faculty(String name, String subject) {
        this.name = name;
        this.subject = subject;
    }

    public void showFaculty() {
        System.out.println("Faculty: " + name + " | Subject: " + subject);
    }
}

// Department class (Part of University via Composition)
class Department {
    private String deptName;

    public Department(String deptName) {
        this.deptName = deptName;
    }

    public void showDepartment() {
        System.out.println("Department: " + deptName);
    }
}

// University class (Composition with Departments, Aggregation with Faculties)
class University {
    private String uniName;
    private ArrayList<Department> departments;
    private ArrayList<Faculty> faculties;

    public University(String uniName) {
        this.uniName = uniName;
        this.departments = new ArrayList<>();
        this.faculties = new ArrayList<>();
    }

    // Add department (Composition)
    public void addDepartment(Department dept) {
        departments.add(dept);
    }

    // Add faculty (Aggregation)
    public void addFaculty(Faculty faculty) {
        faculties.add(faculty);
    }

    // Show university details
    public void showUniversity() {
        System.out.println("\nUniversity: " + uniName);

        System.out.println("Departments:");
        for (Department d : departments) {
            d.showDepartment();
        }

        System.out.println("Faculties:");
        for (Faculty f : faculties) {
            f.showFaculty();
        }
    }

    // Delete University (Composition → delete departments)
    public void deleteUniversity() {
        System.out.println("\nDeleting University: " + uniName);
        departments.clear(); // Departments are destroyed with University
        // Faculties are not destroyed → Aggregation
    }
}

// Main class
public class UniversityExample {
    public static void main(String[] args) {
        // Create University
        University uni = new University("Oxford University");

        // Create Departments (Composition)
        Department d1 = new Department("Computer Science");
        Department d2 = new Department("Mechanical Engineering");

        uni.addDepartment(d1);
        uni.addDepartment(d2);

        // Create Faculties (Aggregation → can exist independently)
        Faculty f1 = new Faculty("Dr. Sharma", "AI & ML");
        Faculty f2 = new Faculty("Dr. Mehta", "Thermodynamics");

        uni.addFaculty(f1);
        uni.addFaculty(f2);

        // Show University structure
        uni.showUniversity();

        // Delete University
        uni.deleteUniversity();

        // Show after deletion
        uni.showUniversity();

        // Faculty can still exist independently
        System.out.println("\nFaculty existing independently (outside university):");
        f1.showFaculty();
        f2.showFaculty();
    }
}
