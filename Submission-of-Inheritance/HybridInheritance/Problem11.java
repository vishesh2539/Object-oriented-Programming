// Superclass: Person
class Person {
    String name;
    int id;

    Person(String name, int id) {
        this.name = name;
        this.id = id;
    }

    void displayInfo() {
        System.out.println("Name: " + name + ", ID: " + id);
    }
}

// Interface: Worker
interface Worker {
    void performDuties();
}

// Subclass: Chef
class Chef extends Person implements Worker {
    String specialty;

    Chef(String name, int id, String specialty) {
        super(name, id);
        this.specialty = specialty;
    }

    @Override
    public void performDuties() {
        System.out.println(name + " is cooking delicious " + specialty + " dishes.");
    }
}

// Subclass: Waiter
class Waiter extends Person implements Worker {
    int tableCount;

    Waiter(String name, int id, int tableCount) {
        super(name, id);
        this.tableCount = tableCount;
    }

    @Override
    public void performDuties() {
        System.out.println(name + " is serving " + tableCount + " tables.");
    }
}

// Main Class
public class Problem11 {
    public static void main(String[] args) {
        Chef chef = new Chef("Raj", 101, "Italian");
        Waiter waiter = new Waiter("Aman", 202, 5);

        System.out.println("----- Chef Details -----");
        chef.displayInfo();
        chef.performDuties();

        System.out.println("\n----- Waiter Details -----");
        waiter.displayInfo();
        waiter.performDuties();

        // Polymorphism using Worker Interface
        System.out.println("\n----- Polymorphism Example -----");
        Worker w1 = chef;
        Worker w2 = waiter;

        w1.performDuties();
        w2.performDuties();
    }
}
