package com.fashionstore.controller;

import com.fashionstore.dao.ProductDao;
import com.fashionstore.dao.ProductDaoImpl;
import com.fashionstore.model.Product;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

public class HomeServlet extends HttpServlet {

    private ProductDao productDao = new com.fashionstore.dao.impl.ProductDaoImpl();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Optional category filter from URL
        String categoryId = request.getParameter("categoryId");

        List<Product> products;

        try {
            if (categoryId != null && !categoryId.isEmpty()) {
                int cid = Integer.parseInt(categoryId);
                products = productDao.getProductsByCategory(cid);
            } else {
                products = productDao.getAllProducts();
            }

            // Send data to JSP
            request.setAttribute("products", products);

            // Forward to home.jsp
            RequestDispatcher rd = request.getRequestDispatcher("/WEB-INF/views/home.jsp");
            rd.forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();

            // fallback error page or empty list
            request.setAttribute("products", null);
            request.getRequestDispatcher("/WEB-INF/views/home.jsp")
                   .forward(request, response);
        }
    }
}