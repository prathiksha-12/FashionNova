package com.fashionstore.dao.impl;

import com.fashionstore.dao.CartDao;
import com.fashionstore.model.Cart;
import com.fashionstore.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import com.fashionstore.model.CartItem;

public class CartDaoImpl implements CartDao {

    private Connection conn = DBConnection.getConnection();

    // ================= GET CART =================
    @Override
    public Cart getCartByUserId(int userId) {

        Cart cart = null;

        try {
            String sql = "SELECT * FROM cart WHERE user_id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                cart = new Cart();
                cart.setId(rs.getInt("id"));
                cart.setUserId(rs.getInt("user_id"));
                cart.setTotalAmount(rs.getDouble("total_amount"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return cart;
    }

    // ================= CREATE CART =================
    @Override
    public int createCart(int userId) {

        int result = 0;

        try {
            String sql = "INSERT INTO cart(user_id, total_amount) VALUES(?,0)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, userId);

            result = ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return result;
    }

    // ================= CLEAR CART =================
    @Override
    public int clearCart(int cartId) {

        int result = 0;

        try {
            String sql = "DELETE FROM cart_item WHERE cart_id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, cartId);

            result = ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return result;
    }

    // ================= ADD TO CART =================
    public void addToCart(int userId, int productId) {

        try {

            // 🔹 1. GET CART
            Cart cart = getCartByUserId(userId);

            int cartId;

            // 🔹 2. IF CART NOT EXIST → CREATE
            if (cart == null) {
                createCart(userId);
                cart = getCartByUserId(userId);
            }

            cartId = cart.getId();

            // 🔹 3. CHECK EXISTING ITEM
            String checkSql = "SELECT * FROM cart_item WHERE cart_id=? AND product_id=?";
            PreparedStatement ps2 = conn.prepareStatement(checkSql);
            ps2.setInt(1, cartId);
            ps2.setInt(2, productId);

            ResultSet rs2 = ps2.executeQuery();

            if (rs2.next()) {
                // 🔹 UPDATE QUANTITY
                String updateSql = "UPDATE cart_item SET quantity = quantity + 1 WHERE cart_id=? AND product_id=?";
                PreparedStatement ps3 = conn.prepareStatement(updateSql);
                ps3.setInt(1, cartId);
                ps3.setInt(2, productId);
                ps3.executeUpdate();

            } else {
                // 🔹 INSERT NEW ITEM

                // GET PRICE
                String priceSql = "SELECT price FROM product WHERE id=?";
                PreparedStatement ps5 = conn.prepareStatement(priceSql);
                ps5.setInt(1, productId);

                ResultSet rs3 = ps5.executeQuery();

                double price = 0;
                if (rs3.next()) {
                    price = rs3.getDouble("price");
                }

                String insertSql = "INSERT INTO cart_item(cart_id, product_id, quantity, price) VALUES(?,?,?,?)";
                PreparedStatement ps4 = conn.prepareStatement(insertSql);

                ps4.setInt(1, cartId);
                ps4.setInt(2, productId);
                ps4.setInt(3, 1);
                ps4.setDouble(4, price);

                ps4.executeUpdate();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ================= GET CART ITEMS =================
    public List<CartItem> getCartItems(int userId) {

        List<CartItem> list = new ArrayList<>();

        try {
            String sql = "SELECT ci.*, p.name FROM cart_item ci " +
                    "JOIN cart c ON ci.cart_id=c.id " +
                    "JOIN product p ON ci.product_id=p.id " +
                    "WHERE c.user_id=?";

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                CartItem item = new CartItem();
                item.setProductId(rs.getInt("product_id"));
                item.setQuantity(rs.getInt("quantity"));
                item.setPrice(rs.getDouble("price"));
                item.setProductName(rs.getString("name"));

                list.add(item);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
 // ================= REMOVE ITEM =================
    public void removeItem(int userId, int productId) {
        try {
            Cart cart = getCartByUserId(userId);
            if (cart == null) return;

            String sql = "DELETE FROM cart_item WHERE cart_id=? AND product_id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, cart.getId());
            ps.setInt(2, productId);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ================= UPDATE QUANTITY =================
    public void updateQuantity(int userId, int productId, int change) {
        try {
            Cart cart = getCartByUserId(userId);
            if (cart == null) return;

            String sql = "UPDATE cart_item SET quantity = quantity + ? WHERE cart_id=? AND product_id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, change);
            ps.setInt(2, cart.getId());
            ps.setInt(3, productId);

            ps.executeUpdate();

            // 🔥 remove if quantity becomes 0
            String deleteZero = "DELETE FROM cart_item WHERE quantity <= 0 AND cart_id=?";
            PreparedStatement ps2 = conn.prepareStatement(deleteZero);
            ps2.setInt(1, cart.getId());
            ps2.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}