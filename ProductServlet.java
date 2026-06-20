package com.fashionstore.controller;

import com.fashionstore.dao.ProductDao;
import com.fashionstore.dao.ProductDaoImpl;
import com.fashionstore.model.Product;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

public class ProductServlet extends HttpServlet {

    private ProductDao productDao = new com.fashionstore.dao.impl.ProductDaoImpl();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String keyword = request.getParameter("search");
        String categoryId = request.getParameter("categoryId");

        List<Product> products;

        try {
            if (keyword != null && !keyword.isEmpty()) {
                // 🔍 SEARCH
                products = productDao.searchProducts(keyword);

            } else if (categoryId != null && !categoryId.isEmpty()) {
                // 📂 CATEGORY FILTER
                int cid = Integer.parseInt(categoryId);
                products = productDao.getProductsByCategory(cid);

            } else {
                // 🛍️ ALL PRODUCTS
                products = productDao.getAllProducts();
            }

            request.setAttribute("products", products);

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("products", null);
        }

        RequestDispatcher rd = request.getRequestDispatcher("/WEB-INF/views/products.jsp");
        rd.forward(request, response);
    }
}