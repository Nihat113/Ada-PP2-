package FinalPrep.Collection;

import java.util.ArrayList;
import java.util.TreeSet;

public class Product implements Comparable<Product> {

    private String name;
    private double price;

    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    // Comparable: sort by price (lowest to highest)
    @Override
    public int compareTo(Product other) {
        return Double.compare(this.price, other.price);
    }

    // Display all products
    public static void displayProducts(ArrayList<Product> product) {
        for (Product p : product) {
            System.out.println(p.name + ": " + p.price);
        }
    }

    // Find maximum price
    public static void findMaxProducts(ArrayList<Product> product) {
        double max = 0;

        for (Product p : product) {
            if (p.price > max) {
                max = p.price;
            }
        }

        System.out.println("Maximum is: " + max);
    }

    // Sort products using TreeSet
    public static void sortProducts(ArrayList<Product> product) {
        TreeSet<Product> sorted = new TreeSet<>();
        sorted.addAll(product);

        for (Product p : sorted) {
            System.out.println(p.name + ": " + p.price);
        }
    }

    public static void main(String[] args) {

        ArrayList<Product> product = new ArrayList<>();

        product.add(new Product("Laptop", 1500));
        product.add(new Product("Mouse", 25));
        product.add(new Product("Keyboard", 75));
        product.add(new Product("Monitor", 300));

        System.out.println("Original products:");
        displayProducts(product);

        System.out.println("\nMaximum price:");
        findMaxProducts(product);

        System.out.println("\nSorted products:");
        sortProducts(product);
    }
}