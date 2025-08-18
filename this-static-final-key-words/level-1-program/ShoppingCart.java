class Product {
    private static double discount = 10.0; // Static discount shared by all products
    private final int productID;           // Final variable (unique, cannot change)
    private String productName;
    private double price;
    private int quantity;

    // Constructor using 'this'
    public Product(int productID, String productName, double price, int quantity) {
        this.productID = productID;
        this.productName = productName;
        this.price = price;
        this.quantity = quantity;
    }

    // Display product details
    public void displayProductDetails() {
        if (this instanceof Product) { // Using instanceof
            System.out.println("Product ID: " + productID);
            System.out.println("Name: " + productName);
            System.out.println("Price: $" + price);
            System.out.println("Quantity: " + quantity);
            System.out.println("Discount: " + discount + "%");
            double finalPrice = (price * quantity) - ((price * quantity) * discount / 100);
            System.out.println("Final Price After Discount: $" + finalPrice);
            System.out.println("----------------------------");
        }
    }

    // Static method to update discount
    public static void updateDiscount(double newDiscount) {
        discount = newDiscount;
    }
}

// Main class
public class ShoppingCart {
    public static void main(String[] args) {
        Product prod1 = new Product(101, "Laptop", 1200, 2);
        Product prod2 = new Product(102, "Smartphone", 800, 5);

        System.out.println("Initial Product Details:");
        prod1.displayProductDetails();
        prod2.displayProductDetails();

        // Update discount for all products
        Product.updateDiscount(15);
        System.out.println("Discount Updated to 15%!\n");

        System.out.println("Product Details After Discount Update:");
        prod1.displayProductDetails();
        prod2.displayProductDetails();
    }
}
