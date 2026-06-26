package models;

import java.util.ArrayList;
import java.util.List;

public class Cart {

    private List<MenuItem> items;

    // Constructor
    public Cart() {
        items = new ArrayList<>();
    }

    // Add item to cart
    public void addItem(MenuItem item) {
        items.add(item);
        System.out.println(item.getName() + " added to cart.");
    }

    // Remove item from cart
    public void removeItem(MenuItem item) {
        items.remove(item);
        System.out.println(item.getName() + " removed from cart.");
    }

    // Get all items
    public List<MenuItem> getItems() {
        return items;
    }

    // Calculate total bill
    public double calculateTotal() {

        double total = 0;

        for (MenuItem item : items) {
            total += item.getPrice();
        }

        return total;
    }

    // Display cart
    public void displayCart() {

        System.out.println("\n===== Cart =====");

        if (items.isEmpty()) {
            System.out.println("Cart is empty.");
            return;
        }

        for (MenuItem item : items) {
            System.out.println(item);
        }

        System.out.println("----------------------");
        System.out.println("Total = ₹" + calculateTotal());
    }

    // Clear cart
    public void clearCart() {
        items.clear();
    }
}