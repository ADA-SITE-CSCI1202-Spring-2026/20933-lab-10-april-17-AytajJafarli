import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

class Product {
    String name;
    double price;
    boolean inStock;

    Product(String name, double price, boolean inStock) {
        this.name = name;
        this.price = price;
        this.inStock = inStock;
    }

    @Override
    public String toString() {
        return name + " ($" + price + ") [In Stock: " + inStock + "]";
    }
}

public class FilteringTask {
    public static void main(String[] args) {
        List<Product> inventory = new ArrayList<>();
        inventory.add(new Product("Headphones", 45.00, true));
        inventory.add(new Product("Gaming Monitor", 300.00, true));
        inventory.add(new Product("Charging Cable", 12.50, false));
        inventory.add(new Product("Phone Case", 15.00, true));

        // Predicate: must be < $50 AND in stock
        Predicate<Product> isAffordable = p -> p.price < 50 && p.inStock;

        // removeIf removes items where the condition is TRUE. 
        // So we remove items that are NOT affordable (negate).
        inventory.removeIf(isAffordable.negate());

        System.out.println("--- Affordable & Available Items ---");
        inventory.forEach(System.out::println);
    }
}