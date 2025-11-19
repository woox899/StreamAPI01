package org.example;

public class Order {
    private String product;
    private Double cost;

    public Order(String product, Double cost) {
        this.product = product;
        this.cost = cost;
    }

    public String getProduct() {
        return product;
    }

    public Double getCoast() {
        return cost;
    }
}