package com.fashionstore.dao;

import com.fashionstore.model.Order;
import java.util.List;

public interface OrderDao {

    int placeOrder(Order order);

    Order getOrderById(int id);

    List<Order> getOrdersByUserId(int userId);

    List<Order> getAllOrders();

    int updateOrderStatus(int orderId, String status);
}