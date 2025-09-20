import java.util.*;

// Patient class
class Patient {
    private String name;
    private boolean hasSymptoms; // condition

    public Patient(String name, boolean hasSymptoms) {
        this.name = name;
        this.hasSymptoms = hasSymptoms;
        System.out.println("Lifeline: Patient_" + name + " created (hasSymptoms=" + hasSymptoms + ")");
    }

    public String getName() { return name; }
    public boolean needsConsultation() { return hasSymptoms; }
}

// Doctor class
class Doctor {
    private String name;

    public Doctor(String name) {
        this.name = name;
        System.out.println("Lifeline: Doctor_" + name + " created");
    }

    // Consult a patient if needed
    public void consult(Patient patient) {
        System.out.println("\nMessage: Doctor_" + name + " -> Patient_" + patient.getName() + " : consultPatient()");
        
        // Conditional (alt/opt box)
        if (patient.needsConsultation()) {
            System.out.println("alt: Patient has symptoms, consultation starts");
            System.out.println("Activation: Doctor_" + name + " starts consulting Patient_" + patient.getName());
            System.out.println("Doctor_" + name + " examines and advises Patient_" + patient.getName());
            System.out.println("Activation: Doctor_" + name + " ends consulting Patient_" + patient.getName());
            System.out.println("<-- Return: consultPatient() completed for Patient_" + patient.getName());
        } else {
            System.out.println("opt: Patient does not need consultation, skipping...");
        }
    }
}

// Hospital class
class Hospital {
    private String name;

    public Hospital(String name) {
        this.name = name;
        System.out.println("Lifeline: Hospital_" + name + " created");
    }

    public void runConsultationScenario() {
        System.out.println("\n=== Consultation Scenario ===");

        Doctor doctor_Smith = new Doctor("Smith");

        // Patients list (loop example)
        List<Patient> patients = Arrays.asList(
            new Patient("Aman", true),
            new Patient("Riya", false),
            new Patient("Vishal", true)
        );

        System.out.println("\nloop: Doctor consults multiple patients");
        for (Patient p : patients) {
            doctor_Smith.consult(p);
        }

        System.out.println("\n=== End of Consultation Scenario ===");
    }
}

// Main class
public class ConditionalLoopExample {
    public static void main(String[] args) {
        Hospital hospital_CityCare = new Hospital("CityCare");
        hospital_CityCare.runConsultationScenario();
    }
}
