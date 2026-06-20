package com.fashionstore.model;

import java.util.List;

public class Cart {

    private int id;
    private int userId;
    private double totalAmount;

    // A cart contains multiple items
    private List<CartItem> items;

    // Default constructor
    public Cart() {
    }

    // Parameterized constructor
    public Cart(int id, int userId, double totalAmount, List<CartItem> items) {
        this.id = id;
        this.userId = userId;
        this.totalAmount = totalAmount;
        this.items = items;
    }

    // Getters and Setters
    public int getId() {
        return id;
    } 

    public void setId(int id) {
        this.id = id;
    } 

    public int getUserId() {
        return userId;
    } 

    public void setUserId(int userId) {
        this.userId = userId;
    } 

    public double getTotalAmount() {
        return totalAmount;
    } 

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    } 

    public List<CartItem> getItems() {
        return items;
    } 

    public void setItems(List<CartItem> items) {
        this.items = items;
    }
}