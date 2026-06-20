package com.fashionstore.util;

import com.fashionstore.dao.*;
import com.fashionstore.dao.impl.CartDaoImpl;
import com.fashionstore.dao.impl.CategoryDaoImpl;
import com.fashionstore.dao.impl.OrderDaoImpl;
import com.fashionstore.dao.impl.ProductDaoImpl;
import com.fashionstore.dao.impl.UserDaoImpl;
import com.fashionstore.model.*;

public class AllDaoTest {

    public static void main(String[] args) {

        System.out.println("=================================");
        System.out.println("   FASHION STORE DAO TEST RUN    ");
        System.out.println("=================================\n");

        // =========================
        // USER TEST
        // =========================
        UserDao userDao = new UserDaoImpl();

        System.out.println("=== USER TEST ===");

        User user = userDao.getUserByEmail("john@fashionstore.com");

        if (user != null) {
            System.out.println("Login User: " + user.getName());
        }

        for (User u : userDao.getAllUsers()) {
            System.out.println(u.getId() + " | " + u.getName() + " | " + u.getEmail());
        }

        System.out.println("\n---------------------------------\n");

        // =========================
        // CATEGORY TEST
        // =========================
        CategoryDao categoryDao = new CategoryDaoImpl();

        System.out.println("=== CATEGORY TEST ===");

        for (Category c : categoryDao.getAllCategories()) {
            System.out.println(c.getId() + " | " + c.getName());
        }

        System.out.println("\n---------------------------------\n");

        // =========================
        // PRODUCT TEST
        // =========================
        ProductDao productDao = new ProductDaoImpl();

        System.out.println("=== PRODUCT TEST ===");

        for (Product p : productDao.getAllProducts()) {
            System.out.println(p.getId() + " | " + p.getName() + " | ₹" + p.getPrice());
        }

        System.out.println("\nProducts in Category 1:");

        for (Product p : productDao.getProductsByCategory(1)) {
            System.out.println(p.getName());
        }

        System.out.println("\n---------------------------------\n");

        // =========================
        // CART TEST
        // =========================
        CartDao cartDao = new CartDaoImpl();

        System.out.println("=== CART TEST ===");

        Cart cart = cartDao.getCartByUserId(2);

        if (cart != null) {
            System.out.println("Cart ID: " + cart.getId());
            System.out.println("Total Amount: ₹" + cart.getTotalAmount());
        } else {
            System.out.println("Cart not found");
        }

        System.out.println("\n---------------------------------\n");

        // =========================
        // ORDER TEST
        // =========================
        OrderDao orderDao = new OrderDaoImpl();

        System.out.println("=== ORDER TEST ===");

        for (Order o : orderDao.getOrdersByUserId(2)) {
            System.out.println(o.getId() + " | ₹" + o.getTotalAmount() + " | " + o.getStatus());
        }

        System.out.println("\n=================================");
        System.out.println("   TEST COMPLETED SUCCESSFULLY   ");
        System.out.println("=================================");
    }
}