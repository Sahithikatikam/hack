
package com.example.myFirstSpring.model;

public class Customer {

    private String customerId;
    private String name;
    private String product;
    private int daysSinceLastPurchase;
    private String riskLevel;

    public Customer(String customerId, String name,
                    String product, int daysSinceLastPurchase,
                    String riskLevel) {

        this.customerId = customerId;
        this.name = name;
        this.product = product;
        this.daysSinceLastPurchase = daysSinceLastPurchase;
        this.riskLevel = riskLevel;
    }

    public String getCustomerId() {
        return customerId;
    }

    public String getName() {
        return name;
    }

    public String getProduct() {
        return product;
    }

    public int getDaysSinceLastPurchase() {
        return daysSinceLastPurchase;
    }

    public String getRiskLevel() {
        return riskLevel;
    }
}
