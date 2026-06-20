package com.fashionstore.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.annotation.WebServlet;

import com.fashionstore.dao.impl.OrderDaoImpl;
import com.fashionstore.model.CartItem;

@WebServlet("/order-details")
public class OrderDetailsServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String idParam = req.getParameter("id");

        if (idParam == null) {
            res.sendRedirect("error.jsp");
            return;
        }

        int orderId = Integer.parseInt(idParam);

        OrderDaoImpl dao = new OrderDaoImpl();
        List<CartItem> items = dao.getOrderItems(orderId);

        req.setAttribute("items", items);

        req.getRequestDispatcher("/WEB-INF/views/order-details.jsp")
           .forward(req, res);
    }
}