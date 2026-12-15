package com.ecommerce.models;

public class Payment {
    // Encapsulated (private) fields
    private boolean loggedIn;
    private int cartCount;
    private double amount;
    private String paymentMethod;

    // Constructor
    public Payment(boolean loggedIn, int cartCount, double amount, String paymentMethod) {
        this.loggedIn = loggedIn;
        this.cartCount = cartCount;
        this.amount = amount;
        this.paymentMethod = paymentMethod;
    }

    // Public Getters & Setters
    public boolean isLoggedIn() {
        return loggedIn;
    }

    public void setLoggedIn(boolean loggedIn) {
        this.loggedIn = loggedIn;
    }

    public int getCartCount() {
        return cartCount;
    }

    public void setCartCount(int cartCount) {
        this.cartCount = cartCount;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }
}
