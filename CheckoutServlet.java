package com.fashionstore.controller;

import com.fashionstore.dao.impl.CartDaoImpl;
import com.fashionstore.dao.impl.OrderDaoImpl;
import com.fashionstore.model.CartItem;
import com.fashionstore.model.User;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
import java.util.List;

@WebServlet("/checkout")
public class CheckoutServlet extends HttpServlet {

    // ================= SHOW CHECKOUT =================
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");

        if (user == null) {
            response.sendRedirect("login");
            return;
        }

        CartDaoImpl cartDao = new CartDaoImpl();
        List<CartItem> items = cartDao.getCartItems(user.getId());

        request.setAttribute("cartItems", items);

        RequestDispatcher rd = request.getRequestDispatcher("/WEB-INF/views/checkout.jsp");
        rd.forward(request, response);
    }

    // ================= PLACE ORDER =================
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");

        if (user == null) {
            response.sendRedirect("login");
            return;
        }

        OrderDaoImpl orderDao = new OrderDaoImpl();
        orderDao.placeOrder(user.getId());

        response.sendRedirect("order-success");
    }
}