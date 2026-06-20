package com.fashionstore.dao.impl;

import com.fashionstore.dao.CartItemDao;
import com.fashionstore.model.CartItem;
import com.fashionstore.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class CartItemDaoImpl implements CartItemDao {

    private Connection conn = DBConnection.getConnection();

    @Override
    public int addCartItem(CartItem item) {

        int result = 0;

        try {
            String sql = "INSERT INTO cart_item(cart_id, product_id, quantity, price) VALUES(?,?,?,?)";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, item.getCartId());
            ps.setInt(2, item.getProductId());
            ps.setInt(3, item.getQuantity());
            ps.setDouble(4, item.getPrice());

            result = ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return result;
    }

    @Override
    public int updateCartItem(CartItem item) {

        int result = 0;

        try {
            String sql = "UPDATE cart_item SET quantity=? WHERE id=?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, item.getQuantity());
            ps.setInt(2, item.getId());

            result = ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return result;
    }

    @Override
    public int removeCartItem(int itemId) {

        int result = 0;

        try {
            String sql = "DELETE FROM cart_item WHERE id=?";

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, itemId);

            result = ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return result;
    }

    @Override
    public List<CartItem> getItemsByCartId(int cartId) {

        List<CartItem> list = new ArrayList<>();

        try {
            String sql = "SELECT * FROM cart_item WHERE cart_id=?";

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, cartId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                CartItem item = new CartItem();

                item.setId(rs.getInt("id"));
                item.setCartId(rs.getInt("cart_id"));
                item.setProductId(rs.getInt("product_id"));
                item.setQuantity(rs.getInt("quantity"));
                item.setPrice(rs.getDouble("price"));

                list.add(item);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}