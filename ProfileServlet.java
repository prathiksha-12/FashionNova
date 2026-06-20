package com.fashionstore.controller;

import com.fashionstore.model.User;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;

@WebServlet("/profile")
public class ProfileServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);

        if (session == null || session.getAttribute("user") == null) {
            res.sendRedirect("login");
            return;
        }

        User user = (User) session.getAttribute("user");

        req.setAttribute("user", user);

        RequestDispatcher rd = req.getRequestDispatcher("/WEB-INF/views/profile.jsp");
        rd.forward(req, res);
    }
}