// Item.java
class Item {
    // Attributes
    int itemCode;
    String itemName;
    double price;

    // Constructor
    Item(int itemCode, String itemName, double price) {
        this.itemCode = itemCode;
        this.itemName = itemName;
        this.price = price;
    }

    // Method to display details
    void displayDetails() {
        System.out.println("Item Details:");
        System.out.println("Item Code : " + itemCode);
        System.out.println("Item Name : " + itemName);
        System.out.println("Price     : ₹" + price);
    }

    // Method to calculate total cost
    double calculateTotalCost(int quantity) {
        return price * quantity;
    }
}

// Main class
public class InventoryTracker {
    public static void main(String[] args) {
        // Create Item object
        Item item1 = new Item(101, "Laptop", 55000.00);

        // Display item details
        item1.displayDetails();

        // Example: Calculate total cost for quantity 3
        int quantity = 3;
        double totalCost = item1.calculateTotalCost(quantity);
        System.out.println("Quantity  : " + quantity);
        System.out.println("Total Cost: ₹" + totalCost);
    }
}
