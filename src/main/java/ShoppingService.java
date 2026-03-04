import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ShoppingService {

    // Simple Product model
    public static class Product {
        private int id;
        private String name;
        private double price;

        public Product(int id, String name, double price) {
            this.id = id;
            this.name = name;
            this.price = price;
        }

        public int getId() { return id; }
        public String getName() { return name; }
        public double getPrice() { return price; }

        @Override
        public String toString() {
            return id + " - " + name + " (₹" + price + ")";
        }
    }

    // Keep insertion order for display
    private List<Product> productList = new ArrayList<>();

    // Fast lookup by id 
    private Map<Integer, Product> productById = new HashMap<>();

    // Add product to the store
    public void addProduct(int id, String name, double price) {
        if (productById.containsKey(id)) {
            System.out.println("Product id already exists: " + id);
            return;
        }
        Product p = new Product(id, name, price);
        productList.add(p);          // keeps order
        productById.put(id, p);      // fast lookup
        System.out.println("Product added: " + name);
    }

    // Get a product by ID (O(1) using HashMap)
    public Product getProductById(int id) {
        return productById.get(id);
    }

    // Fetch all products (in insertion order)
    public List<Product> fetchAllProducts() {
        return productList;
    }

    // Calculate total price of all products
    public double calculateTotalPrice() {
        double total = 0.0;
        for (Product p : productList) {
            total += p.getPrice();
        }
        return total;
    }
}