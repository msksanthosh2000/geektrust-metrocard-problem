package com.example.geektrust.domain;

public class MetroCard {
    String id;
    public double balance;

    public MetroCard(String id, double balance) {
        this.id = id;
        this.balance = balance;
    }

    public void deduct(double amount) {
        balance = balance - amount;
    }

    public void recharge(double amount) {
        balance = balance + amount;
    }
}
