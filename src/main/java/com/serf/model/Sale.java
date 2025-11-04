package com.serf.model;

public class Sale {
    private String productName;
    private int quantity;
    private double total;

    public Sale(String productName, int quantity, double total) {
        this.productName = productName;
        this.quantity = quantity;
        this.total = total;
    }

    public String getProductName() { return productName; }
    public int getQuantity() { return quantity; }
    public double getTotal() { return total; }
}
