package com.workhive.mq_sonarqube.entity;

public class Order {

    private int id;
    private double amount;
    private User user;

    public Order() {
    }

    public Order(int id, double amount, User user) {
        this.id = id;
        this.amount = amount;
        this.user = user;
    }

    // Getter & Setter
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public double calculateTotal() {
        if (amount < 0) {
            return 0;
        }
        return amount; // removed duplication
    }
}
