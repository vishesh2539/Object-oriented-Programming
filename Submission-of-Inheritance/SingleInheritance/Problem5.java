// Superclass: Device
class Device {
    String deviceId;
    String status; // ON or OFF

    // Constructor
    Device(String deviceId, String status) {
        this.deviceId = deviceId;
        this.status = status;
    }

    void displayStatus() {
        System.out.println("Device ID: " + deviceId);
        System.out.println("Status: " + status);
    }
}

// Subclass: Thermostat
class Thermostat extends Device {
    double temperatureSetting;

    // Constructor
    Thermostat(String deviceId, String status, double temperatureSetting) {
        super(deviceId, status); // call parent constructor
        this.temperatureSetting = temperatureSetting;
    }

    @Override
    void displayStatus() {
        super.displayStatus(); // parent details
        System.out.println("Temperature Setting: " + temperatureSetting + " °C");
        System.out.println("---------------------------");
    }
}

// Main class
public class Problem5{
    public static void main(String[] args) {
        Thermostat t1 = new Thermostat("TH123", "ON", 24.5);
        Thermostat t2 = new Thermostat("TH456", "OFF", 20.0);

        // Display status
        t1.displayStatus();
        t2.displayStatus();
    }
}
