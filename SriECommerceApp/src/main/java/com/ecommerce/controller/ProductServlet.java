package com.ecommerce.controller;
import com.ecommerce.dao.ProductDao;
import com.ecommerce.model.Product;

import javax.servlet.ServletException;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

public class ProductServlet extends HttpServlet {
    private ProductDao productDao = new ProductDao();
    protected void doGet(javax.servlet.http.HttpServletRequest request, javax.servlet.http.HttpServletResponse response) throws ServletException, IOException {
        List<Product> list = productDao.findAll();
        request.setAttribute("products", list);
        request.getRequestDispatcher("/views/products.jsp").forward(request, response);
    }
}
