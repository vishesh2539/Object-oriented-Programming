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

    // Consult method simulates activation and message flow
    public void consult(Patient patient) {
        System.out.println("Message: Doctor_" + name + " -> Patient_" + patient.getName() + " : consultPatient()");
        System.out.println("Activation: Doctor_" + name + " starts consulting Patient_" + patient.getName());
        System.out.println("Doctor_" + name + " is discussing symptoms with Patient_" + patient.getName());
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

    // Run consultation scenario with proper message order
    public void runConsultation() {
        System.out.println("\n=== Consultation Scenario ===");

        // Create essential objects
        Doctor doctor_Smith = new Doctor("Smith");
        Patient patient_Aman = new Patient("Aman");
        Patient patient_Riya = new Patient("Riya");

        // Messages top-to-bottom
        doctor_Smith.consult(patient_Aman);
        doctor_Smith.consult(patient_Riya);

        System.out.println("=== End of Consultation ===");
    }
}

// Main class
public class SequenceMessageOrdering {
    public static void main(String[] args) {
        // Lifeline for Hospital
        Hospital hospital_CityCare = new Hospital("CityCare");

        // Run the ordered scenario
        hospital_CityCare.runConsultation();
    }
}
