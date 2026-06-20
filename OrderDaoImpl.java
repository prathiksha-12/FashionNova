package com.fashionstore.dao.impl;

import com.fashionstore.dao.OrderDao;
import com.fashionstore.model.Order;
import com.fashionstore.model.CartItem;
import com.fashionstore.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class OrderDaoImpl implements OrderDao {

    private Connection conn = DBConnection.getConnection();

    @Override
    public int placeOrder(Order order) {

        int result = 0;

        try {
            String sql = "INSERT INTO orders(user_id, total_amount, status, order_date) VALUES(?,?,?,?)";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, order.getUserId());
            ps.setDouble(2, order.getTotalAmount());
            ps.setString(3, order.getStatus());
            ps.setTimestamp(4, order.getOrderDate());

            result = ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return result;
    }

    @Override
    public Order getOrderById(int id) {

        Order order = null;

        try {
            String sql = "SELECT * FROM orders WHERE id=?";

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                order = new Order();

                order.setId(rs.getInt("id"));
                order.setUserId(rs.getInt("user_id"));
                order.setTotalAmount(rs.getDouble("total_amount"));
                order.setStatus(rs.getString("status"));
                order.setOrderDate(rs.getTimestamp("order_date"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return order;
    }

    @Override
    public List<Order> getOrdersByUserId(int userId) {

        List<Order> list = new ArrayList<>();

        try {
            String sql = "SELECT * FROM orders WHERE user_id=?";

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Order order = new Order();

                order.setId(rs.getInt("id"));
                order.setUserId(rs.getInt("user_id"));
                order.setTotalAmount(rs.getDouble("total_amount"));
                order.setStatus(rs.getString("status"));
                order.setOrderDate(rs.getTimestamp("order_date"));

                list.add(order);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    @Override
    public List<Order> getAllOrders() {

        List<Order> list = new ArrayList<>();

        try {
            String sql = "SELECT * FROM orders";

            PreparedStatement ps = conn.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Order order = new Order();

                order.setId(rs.getInt("id"));
                order.setUserId(rs.getInt("user_id"));
                order.setTotalAmount(rs.getDouble("total_amount"));
                order.setStatus(rs.getString("status"));
                order.setOrderDate(rs.getTimestamp("order_date"));

                list.add(order);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    @Override
    public int updateOrderStatus(int orderId, String status) {

        int result = 0;

        try {
            String sql = "UPDATE orders SET status=? WHERE id=?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, status);
            ps.setInt(2, orderId);

            result = ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return result;
    }

    // ================= PLACE ORDER FROM CART =================
    public void placeOrder(int userId) {

        try {

            String cartSql = "SELECT id FROM cart WHERE user_id=?";
            PreparedStatement ps1 = conn.prepareStatement(cartSql);
            ps1.setInt(1, userId);
            ResultSet rs1 = ps1.executeQuery();

            int cartId = 0;
            if (rs1.next()) {
                cartId = rs1.getInt("id");
            }

            String itemSql = "SELECT * FROM cart_item WHERE cart_id=?";
            PreparedStatement ps2 = conn.prepareStatement(itemSql,
                    ResultSet.TYPE_SCROLL_INSENSITIVE,
                    ResultSet.CONCUR_READ_ONLY);

            ps2.setInt(1, cartId);
            ResultSet rs2 = ps2.executeQuery();

            double total = 0;

            while (rs2.next()) {
                total += rs2.getDouble("price") * rs2.getInt("quantity");
            }

            String orderSql = "INSERT INTO orders(user_id, total_amount, status, order_date) VALUES(?,?,?,NOW())";
            PreparedStatement ps3 = conn.prepareStatement(orderSql, Statement.RETURN_GENERATED_KEYS);

            ps3.setInt(1, userId);
            ps3.setDouble(2, total);
            ps3.setString(3, "PLACED");

            ps3.executeUpdate();

            ResultSet rsKey = ps3.getGeneratedKeys();
            int orderId = 0;

            if (rsKey.next()) {
                orderId = rsKey.getInt(1);
            }

            rs2.beforeFirst();

            while (rs2.next()) {

                String insertItem = "INSERT INTO order_item(order_id, product_id, quantity, price) VALUES(?,?,?,?)";
                PreparedStatement ps4 = conn.prepareStatement(insertItem);

                ps4.setInt(1, orderId);
                ps4.setInt(2, rs2.getInt("product_id"));
                ps4.setInt(3, rs2.getInt("quantity"));
                ps4.setDouble(4, rs2.getDouble("price"));

                ps4.executeUpdate();
            }

            String clearSql = "DELETE FROM cart_item WHERE cart_id=?";
            PreparedStatement ps5 = conn.prepareStatement(clearSql);
            ps5.setInt(1, cartId);
            ps5.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ================= FIXED: GET ORDER ITEMS =================
    public List<CartItem> getOrderItems(int orderId) {

        List<CartItem> items = new ArrayList<>();

        try {
            String sql =
                "SELECT oi.product_id, oi.quantity, oi.price, " +
                "p.name AS product_name " +
                "FROM order_item oi " +
                "JOIN product p ON oi.product_id = p.id " +
                "WHERE oi.order_id=?";

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, orderId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                CartItem item = new CartItem();

                item.setProductId(rs.getInt("product_id"));
                item.setQuantity(rs.getInt("quantity"));
                item.setPrice(rs.getDouble("price"));

                // ⭐ IMPORTANT: add product name field in model
                item.setProductName(rs.getString("product_name"));

                items.add(item);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return items;
    }
  
}