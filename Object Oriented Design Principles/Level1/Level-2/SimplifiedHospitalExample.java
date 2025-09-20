import java.util.*;

// Patient class
class Patient {
    private String name;

    public Patient(String name) {
        this.name = name;
    }

    public String getName() { return name; }
}

// Doctor class
class Doctor {
    private String name;

    public Doctor(String name) {
        this.name = name;
    }

    // Consult with a patient (essential interaction)
    public void consult(Patient patient) {
        System.out.println("Doctor_" + name + " consulted Patient_" + patient.getName());
    }
}

// Hospital class
class Hospital {
    private String name;

    public Hospital(String name) {
        this.name = name;
    }

    // Essential scenario: one doctor consulting two patients
    public void runConsultationScenario() {
        Doctor doctor_Smith = new Doctor("Smith");
        Patient patient_Aman = new Patient("Aman");
        Patient patient_Riya = new Patient("Riya");

        // Limited essential interactions
        doctor_Smith.consult(patient_Aman);
        doctor_Smith.consult(patient_Riya);
    }
}

// Main class
public class SimplifiedHospitalExample {
    public static void main(String[] args) {
        Hospital hospital_CityCare = new Hospital("CityCare Hospital");

        // Run the simplified scenario
        hospital_CityCare.runConsultationScenario();
    }
}
