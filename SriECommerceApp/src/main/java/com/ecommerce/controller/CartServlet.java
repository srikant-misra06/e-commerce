package com.ecommerce.controller;
import com.ecommerce.dao.ProductDao;
import com.ecommerce.model.Product;

import javax.servlet.ServletException;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.*;

public class CartServlet extends HttpServlet {
    private ProductDao productDao = new ProductDao();
    protected void doGet(javax.servlet.http.HttpServletRequest request, javax.servlet.http.HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        List<Integer> cart = (List<Integer>) session.getAttribute("cart");
        List<Product> items = new ArrayList<>();
        if (cart!=null) {
            for (Integer pid: cart) {
                Product p = productDao.findById(pid);
                if (p!=null) items.add(p);
            }
        }
        request.setAttribute("items", items);
        request.getRequestDispatcher("/views/cart.jsp").forward(request, response);
    }
}
