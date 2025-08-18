class Vehicle {
    private static double registrationFee = 500; // Static variable shared across all vehicles
    private final String registrationNumber;     // Final variable (unique per vehicle)
    private String ownerName;
    private String vehicleType;

    // Constructor using 'this'
    public Vehicle(String registrationNumber, String ownerName, String vehicleType) {
        this.registrationNumber = registrationNumber;
        this.ownerName = ownerName;
        this.vehicleType = vehicleType;
    }

    // Display vehicle details
    public void displayVehicleDetails() {
        if (this instanceof Vehicle) { // Using instanceof
            System.out.println("Registration Number: " + registrationNumber);
            System.out.println("Owner Name: " + ownerName);
            System.out.println("Vehicle Type: " + vehicleType);
            System.out.println("Registration Fee: Rs." + registrationFee);
            System.out.println("----------------------------");
        }
    }

    // Static method to update registration fee
    public static void updateRegistrationFee(double newFee) {
        registrationFee = newFee;
        System.out.println("Registration Fee updated to: Rs." + registrationFee);
    }
}

// Main class
public class VehicleSystem {
    public static void main(String[] args) {
        Vehicle vehicle1 = new Vehicle("XYZ123", "Aman", "Car");
        Vehicle vehicle2 = new Vehicle("ABC789", "Raj", "Motorcycle");

        System.out.println("Initial Vehicle Details:");
        vehicle1.displayVehicleDetails();
        vehicle2.displayVehicleDetails();

        // Update fee for all vehicles
        Vehicle.updateRegistrationFee(750);

        System.out.println("After Updating Registration Fee:");
        vehicle1.displayVehicleDetails();
        vehicle2.displayVehicleDetails();
    }
}
