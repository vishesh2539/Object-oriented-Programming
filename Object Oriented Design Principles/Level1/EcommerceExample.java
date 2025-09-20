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

// Order Class (Aggregation of Products)
class Order {
    private static int counter = 1;  // Auto-generate Order IDs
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

    public List<Product> getProducts() {
        return products;
    }

    public double getTotalAmount() {
        double total = 0;
        for (Product p : products) {
            total += p.getPrice();
        }
        return total;
    }

    @Override
    public String toString() {
        return "Order ID: " + orderId + ", Products: " + products + ", Total: ₹" + getTotalAmount();
    }
}

// Customer Class (Places Orders)
class Customer {
    private String name;
    private List<Order> orders;

    public Customer(String name) {
        this.name = name;
        this.orders = new ArrayList<>();
    }

    public String getName() { return name; }

    public void placeOrder(Order order) {
        orders.add(order);
        System.out.println(name + " placed Order #" + order.getOrderId());
    }

    public void viewOrders() {
        System.out.println("\nOrders of " + name + ":");
        for (Order order : orders) {
            System.out.println(order);
        }
    }
}

// Main Class
public class EcommerceExample {
    public static void main(String[] args) {
        // Products
        Product p1 = new Product("Laptop", 55000);
        Product p2 = new Product("Smartphone", 25000);
        Product p3 = new Product("Headphones", 2000);

        // Customer
        Customer c1 = new Customer("Vishesh");

        // First Order
        Order o1 = new Order();
        o1.addProduct(p1);
        o1.addProduct(p3);
        c1.placeOrder(o1);

        // Second Order
        Order o2 = new Order();
        o2.addProduct(p2);
        c1.placeOrder(o2);

        // View Customer's Orders
        c1.viewOrders();
    }
}
