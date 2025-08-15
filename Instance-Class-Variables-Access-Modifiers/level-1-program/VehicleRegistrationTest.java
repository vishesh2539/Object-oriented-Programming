class Vehicle {
    // Instance variables
    String ownerName;
    String vehicleType;

    // Class variable (shared for all vehicles)
    static double registrationFee = 5000;

    // Constructor
    public Vehicle(String ownerName, String vehicleType) {
        this.ownerName = ownerName;
        this.vehicleType = vehicleType;
    }

    // Instance method to display vehicle details
    public void displayVehicleDetails() {
        System.out.println("Owner Name: " + ownerName);
        System.out.println("Vehicle Type: " + vehicleType);
        System.out.println("Registration Fee: ₹" + registrationFee);
    }

    // Class method to update registration fee
    public static void updateRegistrationFee(double newFee) {
        registrationFee = newFee;
        System.out.println("Registration fee updated to ₹" + registrationFee);
    }
}

public class VehicleRegistrationTest {
    public static void main(String[] args) {
        // Creating vehicles
        Vehicle v1 = new Vehicle("Amit Sharma", "Car");
        Vehicle v2 = new Vehicle("Priya Verma", "Bike");

        // Displaying details before fee update
        System.out.println("=== Before Fee Update ===");
        v1.displayVehicleDetails();
        System.out.println();
        v2.displayVehicleDetails();

        // Updating registration fee
        System.out.println("\n=== Updating Registration Fee ===");
        Vehicle.updateRegistrationFee(6000);

        // Displaying details after fee update
        System.out.println("\n=== After Fee Update ===");
        v1.displayVehicleDetails();
        System.out.println();
        v2.displayVehicleDetails();
    }
}
