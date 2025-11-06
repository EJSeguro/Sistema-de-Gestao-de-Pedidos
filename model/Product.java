package model;

import util.ObjectValidator;

public class Product {
    private static int idCounter = 0;
    private final int id;
    private String name;
    private double price;

    public Product(String name, double price) {
        ObjectValidator.validateRequired(name, "nome");
        ObjectValidator.validateRequired(price, "preço");
        this.id = ++idCounter;
        this.name = name;
        this.price = price;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }

    public void setName(String name) {
        ObjectValidator.validateRequired(name, "nome");
        this.name = name;
    }

    public void setPrice(double price) {
        ObjectValidator.validateRequired(price, "preço");
        this.price = price;
    }
}