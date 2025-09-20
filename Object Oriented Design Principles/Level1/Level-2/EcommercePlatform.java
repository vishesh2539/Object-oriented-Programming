import java.util.*;

// Product Class
class Product {
    private String name;
    private double price;

    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() { return name; }
    public double getPrice() { return price; }

    @Override
    public String toString() {
        return name + " (₹" + price + ")";
    }
}

// Order Class
class Order {
    private static int counter = 1;  
    private int orderId;
    private List<Product> products;

    public Order() {
        this.orderId = counter++;
        this.products = new ArrayList<>();
    }

    public int getOrderId() { return orderId; }

    public void addProduct(Product product) {
        products.add(product);
    }

    public List<Product> getProducts() { return products; }

    public double getTotalAmount() {
        double total = 0;
        for (Product p : products) total += p.getPrice();
        return total;
    }

    @Override
    public String toString() {
        return "Order#" + orderId + ", Products: " + products + ", Total: ₹" + getTotalAmount();
    }
}

// Customer Class
class Customer {
    private String name;
    private List<Order> orders;

    public Customer(String name) {
        this.name = name;
        this.orders = new ArrayList<>();
    }

    public String getName() { return name; }

    // Place an order
    public void placeOrder(Order order) {
        orders.add(order);
        System.out.println("Customer_" + name + " placed " + order);
    }

    public void viewOrders() {
        System.out.println("\nCustomer_" + name + "'s Orders:");
        for (Order order : orders) {
            System.out.println(order);
        }
    }
}

// Main Class
public class EcommercePlatform {
    public static void main(String[] args) {
        // Products
        Product product_Laptop = new Product("Laptop", 55000);
        Product product_Smartphone = new Product("Smartphone", 25000);
        Product product_Headphones = new Product("Headphones", 2000);

        // Customer
        Customer customer_Vishesh = new Customer("Vishesh");

        // Orders
        Order order_1 = new Order();
        order_1.addProduct(product_Laptop);
        order_1.addProduct(product_Headphones);
        customer_Vishesh.placeOrder(order_1);

        Order order_2 = new Order();
        order_2.addProduct(product_Smartphone);
        customer_Vishesh.placeOrder(order_2);

        // View orders
        customer_Vishesh.viewOrders();
    }
}
