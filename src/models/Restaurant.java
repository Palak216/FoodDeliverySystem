package models;

import java.util.ArrayList;
import java.util.List;

public class Restaurant {

    private int id;
    private String name;
    private String address;
    private List<MenuItem> menu;

    public Restaurant(int id, String name, String address) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.menu = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public List<MenuItem> getMenu() {
        return menu;
    }

    public void addItem(MenuItem item) {
        menu.add(item);
    }

    public void removeItem(MenuItem item) {
        menu.remove(item);
    }

    public void displayMenu() {
        System.out.println("===== " + name + " Menu =====");

        for (MenuItem item : menu) {
            System.out.println(item);
        }
    }

    @Override
    public String toString() {
        return "Restaurant{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", address='" + address + '\'' +
                '}';
    }
}