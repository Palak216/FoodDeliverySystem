package main;

import models.*;

public class Main {

    public static void main(String[] args) {

        // Create Restaurant
        Restaurant dominos = new Restaurant(1, "Domino's", "Delhi");

        // Create Menu Items
        MenuItem pizza = new MenuItem(1, "Pizza", 299);
        MenuItem burger = new MenuItem(2, "Burger", 149);
        MenuItem coke = new MenuItem(3, "Coke", 49);

        // Add items to restaurant menu
        dominos.addItem(pizza);
        dominos.addItem(burger);
        dominos.addItem(coke);

        // Display restaurant menu
        dominos.displayMenu();

        // Create User
        User user = new User(101, "Palak", "palak@gmail.com");

        // Add items to user's cart
        user.getCart().addItem(pizza);
        user.getCart().addItem(coke);

        // Display cart
        user.getCart().displayCart();
    }
}