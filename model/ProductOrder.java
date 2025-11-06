package model;

import util.ObjectValidator;

public class ProductOrder {
    private final Product product;
    private final int quantity;

    public ProductOrder(Product product, int quantity) {
        ObjectValidator.validateRequired(product, "produto");
        ObjectValidator.validateRequired(quantity, "quantidade");
        this.product = product;
        this.quantity = quantity;
    }

    public Product getProduct() { return product; }
    public int getQuantity() { return quantity; }

    public double getSubtotal() {
        return product.getPrice() * quantity;
    }
}