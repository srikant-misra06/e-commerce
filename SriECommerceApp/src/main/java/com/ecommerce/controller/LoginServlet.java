package com.ecommerce.controller;
import com.ecommerce.dao.UserDao;
import com.ecommerce.model.User;
import com.ecommerce.util.HashUtil;

import javax.servlet.ServletException;
import javax.servlet.http.*;
import java.io.IOException;

public class LoginServlet extends HttpServlet {
    private UserDao userDao = new UserDao();
    protected void doPost(javax.servlet.http.HttpServletRequest request, javax.servlet.http.HttpServletResponse response) throws ServletException, IOException {
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        User u = userDao.findByEmail(email);
        if (u!=null && u.getPasswordHash().equals(HashUtil.sha256(password))) {
            request.getSession().setAttribute("user", u);
            response.sendRedirect(request.getContextPath()+"/products");
        } else {
            response.sendRedirect(request.getContextPath()+"/views/login.jsp?error=1");
        }
    }
}
