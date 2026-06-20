package com.fashionstore.model;

public class CartItem {

    private int id;
    private int cartId;
    private int productId;
    private int quantity;
    private double price;
    private String productName;
    private String image;
    // price of single product at time of adding

    // Default constructor
    public CartItem() {
    }

    // Parameterized constructor
    public CartItem(int id, int cartId, int productId, int quantity, double price) {
        this.id = id;
        this.cartId = cartId;
        this.productId = productId;
        this.quantity = quantity;
        this.price = price;
    }

    // Getters and Setters
    public int getId() {
        return id;
    } 

    public void setId(int id) {
        this.id = id;
    } 

    public int getCartId() {
        return cartId;
    } 

    public void setCartId(int cartId) {
        this.cartId = cartId;
    } 

    public int getProductId() {
        return productId;
    } 

    public void setProductId(int productId) {
        this.productId = productId;
    } 

    public int getQuantity() {
        return quantity;
    } 

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    } 

    public double getPrice() {
        return price;
    } 

    public void setPrice(double price) {
        this.price = price;
    }
    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }
    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }
}