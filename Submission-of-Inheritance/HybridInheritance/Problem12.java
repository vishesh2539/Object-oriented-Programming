// Superclass: Vehicle
class Vehicle {
    int maxSpeed;
    String model;

    Vehicle(int maxSpeed, String model) {
        this.maxSpeed = maxSpeed;
        this.model = model;
    }

    void displayInfo() {
        System.out.println("Model: " + model + ", Max Speed: " + maxSpeed + " km/h");
    }
}

// Interface: Refuelable
interface Refuelable {
    void refuel();
}

// Subclass: ElectricVehicle
class ElectricVehicle extends Vehicle {
    int batteryCapacity; // in kWh

    ElectricVehicle(int maxSpeed, String model, int batteryCapacity) {
        super(maxSpeed, model);
        this.batteryCapacity = batteryCapacity;
    }

    void charge() {
        System.out.println(model + " is charging with battery capacity: " + batteryCapacity + " kWh");
    }
}

// Subclass: PetrolVehicle (implements Refuelable)
class PetrolVehicle extends Vehicle implements Refuelable {
    int fuelTankCapacity; // in Liters

    PetrolVehicle(int maxSpeed, String model, int fuelTankCapacity) {
        super(maxSpeed, model);
        this.fuelTankCapacity = fuelTankCapacity;
    }

    @Override
    public void refuel() {
        System.out.println(model + " is refueling with tank capacity: " + fuelTankCapacity + " liters");
    }
}

// Main Class
public class Problem12{
    public static void main(String[] args) {
        ElectricVehicle tesla = new ElectricVehicle(250, "Tesla Model S", 100);
        PetrolVehicle swift = new PetrolVehicle(180, "Maruti Swift", 45);

        System.out.println("----- Electric Vehicle -----");
        tesla.displayInfo();
        tesla.charge();

        System.out.println("\n----- Petrol Vehicle -----");
        swift.displayInfo();
        swift.refuel();

        // Polymorphism Example
        System.out.println("\n----- Polymorphism with Refuelable Interface -----");
        Refuelable r1 = swift; // PetrolVehicle can be referred by Refuelable
        r1.refuel();
    }
}
