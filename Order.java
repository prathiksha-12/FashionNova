package com.fashionstore.model;

import java.sql.Timestamp;
import java.util.List;

public class Order {

    private int id;
    private int userId;
    private double totalAmount;
    private String status;   // PENDING, CONFIRMED, SHIPPED, DELIVERED, CANCELLED
    private Timestamp orderDate;

    // One order has multiple items
    private List<OrderItem> items;

    // Default constructor
    public Order() {
    }

    // Parameterized constructor
    public Order(int id, int userId, double totalAmount, String status,
                 Timestamp orderDate, List<OrderItem> items) {
        this.id = id;
        this.userId = userId;
        this.totalAmount = totalAmount;
        this.status = status;
        this.orderDate = orderDate;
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

    public String getStatus() {
        return status;
    } 

    public void setStatus(String status) {
        this.status = status;
    } 

    public Timestamp getOrderDate() {
        return orderDate;
    } 

    public void setOrderDate(Timestamp orderDate) {
        this.orderDate = orderDate;
    } 

    public List<OrderItem> getItems() {
        return items;
    } 

    public void setItems(List<OrderItem> items) {
        this.items = items;
    }
}