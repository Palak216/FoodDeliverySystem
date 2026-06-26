package models;

import java.util.ArrayList;
import java.util.List;

public class Order {

    private int orderId;
    private User user;
    private List<MenuItem> items;
    private double totalAmount;
    private OrderStatus status;

    public Order(int orderId, User user) {
        this.orderId = orderId;
        this.user = user;
        this.items = new ArrayList<>(user.getCart().getItems());
        this.totalAmount = user.getCart().calculateTotal();
        this.status = OrderStatus.PLACED;
    }
    public int getOrderId() {
        return orderId;
    }public User getUser() {
        return user;
    }public List<MenuItem> getItems() {
        return items;
    }public double getTotalAmount() {
        return totalAmount;
    }public OrderStatus getStatus() {
        return status;
    }public void updateStatus(OrderStatus status) {
        this.status = status;
    }

    // Display Order
    public void displayOrder() {

        System.out.println("\n========== ORDER ==========");

        System.out.println("Order ID : " + orderId);
        System.out.println("Customer : " + user.getName());

        System.out.println("\nItems:");

        for (MenuItem item : items) {
            System.out.println(item);
        }

        System.out.println("---------------------------");
        System.out.println("Total  :Rs " + totalAmount);
        System.out.println("Status : " + status);
        System.out.println("===========================");
    }
}