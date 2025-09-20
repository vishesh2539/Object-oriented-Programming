// Patient class
class Patient {
    private String name;

    public Patient(String name) {
        this.name = name;
        System.out.println("Lifeline: Patient_" + name + " created");
    }

    public String getName() {
        return name;
    }
}

// Doctor class
class Doctor {
    private String name;

    public Doctor(String name) {
        this.name = name;
        System.out.println("Lifeline: Doctor_" + name + " created");
    }

    // Consult method represents activation
    public void consult(Patient patient) {
        System.out.println("Activation: Doctor_" + name + " starts consulting Patient_" + patient.getName());
        // Simulate some task
        System.out.println("Doctor_" + name + " is discussing symptoms with Patient_" + patient.getName());
        System.out.println("Activation: Doctor_" + name + " ends consulting Patient_" + patient.getName());
    }
}

// Main class
public class LifelineActivationExample {
    public static void main(String[] args) {
        System.out.println("=== Start of Hospital Scenario ===");

        // Lifelines
        Doctor doctor_Smith = new Doctor("Smith");        // Lifeline for Doctor
        Patient patient_Aman = new Patient("Aman");       // Lifeline for Patient
        Patient patient_Riya = new Patient("Riya");       // Lifeline for Patient

        System.out.println("\n=== Consultation Begins ===");

        // Activation bars
        doctor_Smith.consult(patient_Aman);
        doctor_Smith.consult(patient_Riya);

        System.out.println("\n=== End of Hospital Scenario ===");
    }
}
