package com.ecommerce.controller;
import com.ecommerce.dao.ProductDao;
import com.ecommerce.model.Product;
import javax.servlet.ServletException;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.*;

public class AddToCartServlet extends HttpServlet {
    private ProductDao productDao = new ProductDao();
    protected void doPost(javax.servlet.http.HttpServletRequest request, javax.servlet.http.HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        List<Integer> cart = (List<Integer>) session.getAttribute("cart");
        if (cart==null) { cart = new ArrayList<>(); session.setAttribute("cart", cart); }
        try {
            int pid = Integer.parseInt(request.getParameter("productId"));
            cart.add(pid);
        } catch (Exception e) {}
        response.sendRedirect(request.getContextPath()+"/cart");
    }
}
