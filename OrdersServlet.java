package com.fashionstore.controller;

import com.fashionstore.dao.OrderDao;
import com.fashionstore.dao.impl.OrderDaoImpl;
import com.fashionstore.model.Order;
import com.fashionstore.model.User;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
import java.util.List;

@WebServlet("/orders")
public class OrdersServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("login");
            return;
        }

        User user = (User) session.getAttribute("user");

        OrderDao orderDao = new OrderDaoImpl();
        List<Order> orders = orderDao.getOrdersByUserId(user.getId());

        request.setAttribute("orders", orders);

        RequestDispatcher rd = request.getRequestDispatcher("/WEB-INF/views/orders.jsp");
        rd.forward(request, response);
    }
}