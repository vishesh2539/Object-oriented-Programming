import java.util.ArrayList;

// Patient class
class Patient {
    private String name;
    private ArrayList<Doctor> doctors; // many-to-many with Doctor

    public Patient(String name) {
        this.name = name;
        this.doctors = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    // Add doctor to patient’s list
    public void addDoctor(Doctor doctor) {
        if (!doctors.contains(doctor)) {
            doctors.add(doctor);
        }
    }

    // View doctors consulted
    public void viewDoctors() {
        System.out.println("\nPatient: " + name + " consulted doctors:");
        for (Doctor d : doctors) {
            System.out.println("- Dr. " + d.getName());
        }
    }
}

// Doctor class
class Doctor {
    private String name;
    private String specialization;
    private ArrayList<Patient> patients; // many-to-many with Patient

    public Doctor(String name, String specialization) {
        this.name = name;
        this.specialization = specialization;
        this.patients = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    // Consult with patient (communication)
    public void consult(Patient patient) {
        if (!patients.contains(patient)) {
            patients.add(patient);
            patient.addDoctor(this); // maintain bidirectional association
        }
        System.out.println("Dr. " + name + " (" + specialization + ") consulted patient " + patient.getName());
    }

    // View patients treated
    public void viewPatients() {
        System.out.println("\nDr. " + name + " has consulted patients:");
        for (Patient p : patients) {
            System.out.println("- " + p.getName());
        }
    }
}

// Hospital class (aggregates doctors and patients)
class Hospital {
    private String hospitalName;
    private ArrayList<Doctor> doctors;
    private ArrayList<Patient> patients;

    public Hospital(String hospitalName) {
        this.hospitalName = hospitalName;
        this.doctors = new ArrayList<>();
        this.patients = new ArrayList<>();
    }

    public void addDoctor(Doctor doctor) {
        doctors.add(doctor);
    }

    public void addPatient(Patient patient) {
        patients.add(patient);
    }

    public void showHospital() {
        System.out.println("\nHospital: " + hospitalName);

        System.out.println("Doctors:");
        for (Doctor d : doctors) {
            System.out.println("- Dr. " + d.getName() + " (" + d.specialization + ")");
        }

        System.out.println("Patients:");
        for (Patient p : patients) {
            System.out.println("- " + p.getName());
        }
    }
}

// Main class
public class HospitalAssociationExample {
    public static void main(String[] args) {
        // Create hospital
        Hospital hospital = new Hospital("City Care Hospital");

        // Create doctors
        Doctor d1 = new Doctor("Sharma", "Cardiologist");
        Doctor d2 = new Doctor("Mehta", "Neurologist");

        // Create patients
        Patient p1 = new Patient("Aman");
        Patient p2 = new Patient("Riya");
        Patient p3 = new Patient("Vishal");

        // Add doctors and patients to hospital
        hospital.addDoctor(d1);
        hospital.addDoctor(d2);
        hospital.addPatient(p1);
        hospital.addPatient(p2);
        hospital.addPatient(p3);

        // Consultations (communication)
        d1.consult(p1);
        d1.consult(p2);
        d2.consult(p2);
        d2.consult(p3);

        // Show hospital info
        hospital.showHospital();

        // Show details
        d1.viewPatients();
        d2.viewPatients();

        p1.viewDoctors();
        p2.viewDoctors();
        p3.viewDoctors();
    }
}
