package com.fashionstore.controller;

import javax.servlet.*;
import javax.servlet.http.*;

import com.fashionstore.dao.impl.CartDaoImpl;
import com.fashionstore.model.CartItem;
import com.fashionstore.model.User;

import javax.servlet.annotation.WebServlet;
import java.io.IOException;
import java.util.List;

@WebServlet("/cart")   // ✅ THIS IS REQUIRED
public class CartServlet extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
	        throws ServletException, IOException {

	    HttpSession session = request.getSession();
	    User user = (User) session.getAttribute("user");

	    if (user == null) {
	        response.sendRedirect("login");
	        return;
	    }

	    int userId = user.getId();

	    CartDaoImpl dao = new CartDaoImpl();
	    request.setAttribute("cartItems", dao.getCartItems(userId));

	    RequestDispatcher rd = request.getRequestDispatcher("/WEB-INF/views/cart.jsp");
	    rd.forward(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
	        throws ServletException, IOException {

	    HttpSession session = request.getSession();
	    User user = (User) session.getAttribute("user");

	    if (user == null) {
	        response.sendRedirect("login");
	        return;
	    }

	    int userId = user.getId();

	    String action = request.getParameter("action");
	    int productId = Integer.parseInt(request.getParameter("productId"));

	    CartDaoImpl dao = new CartDaoImpl();

	    if ("add".equals(action)) {
	        dao.addToCart(userId, productId);
	    } else if ("remove".equals(action)) {
	        dao.removeItem(userId, productId);
	    } else if ("increase".equals(action)) {
	        dao.updateQuantity(userId, productId, 1);
	    } else if ("decrease".equals(action)) {
	        dao.updateQuantity(userId, productId, -1);
	    }

	    response.sendRedirect("cart");
	}
}