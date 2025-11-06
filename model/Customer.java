package model;

import util.ObjectValidator;

public class Customer {
    private static int idCounter = 0;
    private final int id;
    private String name;
    private String email;

    public Customer(String name, String email) {
        ObjectValidator.validateRequired(name, "nome");
        ObjectValidator.validateRequired(email, "email");
        this.id = ++idCounter;
        this.name = name;
        this.email = email;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }

    public void setName(String name) {
        ObjectValidator.validateRequired(name, "nome");
        this.name = name;
    }

    public void setEmail(String email) {
        ObjectValidator.validateRequired(email, "email");
        this.email = email;
    }
}
