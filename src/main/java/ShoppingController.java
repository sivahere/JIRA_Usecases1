public class ShoppingController {

    public static void main(String[] args) {

        ShoppingService shop = new ShoppingService();

        // Add products
        shop.addProduct(101, "T-Shirt", 499.0);
        shop.addProduct(102, "Shoes", 1599.0);
        shop.addProduct(103, "Watch", 899.0);

        // Get single product by the id
        ShoppingService.Product p = shop.getProductById(102);
        System.out.println("\nProduct Found: " + p);

        // Fetch all
        System.out.println("\nAll Products:");
        for (ShoppingService.Product prod : shop.fetchAllProducts()) {
            System.out.println("- " + prod);
        }

        // Total price
        double total = shop.calculateTotalPrice();
        System.out.println("\nTotal Price: ₹" + total);
    }
}