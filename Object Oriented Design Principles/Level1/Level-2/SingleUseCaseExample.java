// Patient class
class Patient {
    private String name;

    public Patient(String name) {
        this.name = name;
        System.out.println("Lifeline: Patient_" + name + " created");
    }

    public String getName() { return name; }
}

// Doctor class
class Doctor {
    private String name;

    public Doctor(String name) {
        this.name = name;
        System.out.println("Lifeline: Doctor_" + name + " created");
    }

    // Focused use case: consult a single patient
    public void consultPatient(Patient patient) {
        System.out.println("\nMessage: Doctor_" + name + " -> Patient_" + patient.getName() + " : consultPatient()");
        System.out.println("Activation: Doctor_" + name + " starts consulting Patient_" + patient.getName());
        System.out.println("Doctor_" + name + " examines and advises Patient_" + patient.getName());
        System.out.println("Activation: Doctor_" + name + " ends consulting Patient_" + patient.getName());
        System.out.println("<-- Return: consultPatient() completed for Patient_" + patient.getName());
    }
}

// Hospital class
class Hospital {
    private String name;

    public Hospital(String name) {
        this.name = name;
        System.out.println("Lifeline: Hospital_" + name + " created");
    }

    // Single focused scenario: one patient consultation
    public void singlePatientConsultationScenario() {
        System.out.println("\n=== Use Case: Single Patient Consultation ===");

        Doctor doctor_Smith = new Doctor("Smith");
        Patient patient_Aman = new Patient("Aman");

        // Single use case
        doctor_Smith.consultPatient(patient_Aman);

        System.out.println("\n=== End of Use Case ===");
    }
}

// Main class
public class SingleUseCaseExample {
    public static void main(String[] args) {
        Hospital hospital_CityCare = new Hospital("CityCare");
        hospital_CityCare.singlePatientConsultationScenario();
    }
}
