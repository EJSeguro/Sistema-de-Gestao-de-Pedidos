package model;

import util.ObjectValidator;
import java.util.List;

public class Order {
    private static int idCounter = 0;
    private final int id;
    private final Customer customer;
    private final List<ProductOrder> items;
    private String status;
    private final double totalPrice;

    public Order(Customer customer, List<ProductOrder> items, String status) {
        ObjectValidator.validateRequired(customer, "cliente");
        ObjectValidator.validateRequired(items, "itens");
        ObjectValidator.validateRequired(status, "status");
        this.id = ++idCounter;
        this.customer = customer;
        this.items = items;
        this.status = status;
        this.totalPrice = calculateTotal();
    }

    private double calculateTotal() {
        return items.stream().mapToDouble(ProductOrder::getSubtotal).sum();
    }

    public int getId() { return id; }
    public Customer getCustomer() { return customer; }
    public List<ProductOrder> getItems() { return items; }
    public String getStatus() { return status; }
    public double getTotalPrice() { return totalPrice; }

    public void setStatus(String status) {
        ObjectValidator.validateRequired(status, "status");
        this.status = status;
    }
}