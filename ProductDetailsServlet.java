package com.fashionstore.controller;

import com.fashionstore.dao.ProductDao;
import com.fashionstore.dao.impl.ProductDaoImpl;
import com.fashionstore.model.Product;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;  // ✅ IMPORTANT
import java.io.IOException;

@WebServlet("/product")   // ✅ THIS LINE FIXES EVERYTHING
public class ProductDetailsServlet extends HttpServlet {

    private ProductDao productDao = new ProductDaoImpl();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        System.out.println("ProductDetailsServlet HIT"); // ✅ debug

        int id = Integer.parseInt(request.getParameter("id"));

        Product product = productDao.getProductById(id);

        request.setAttribute("product", product);


        RequestDispatcher rd = request.getRequestDispatcher("/WEB-INF/views/product-details.jsp");
        rd.forward(request, response);
    }
}