package com.ecommerce.controller;
import javax.servlet.ServletException;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.*;

public class CheckoutServlet extends HttpServlet {
    protected void doPost(javax.servlet.http.HttpServletRequest request, javax.servlet.http.HttpServletResponse response) throws ServletException, IOException {
        // For demo: just clear cart and show success
        HttpSession session = request.getSession();
        session.removeAttribute("cart");
        request.getRequestDispatcher("/views/checkout-success.jsp").forward(request, response);
    }
}
