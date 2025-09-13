package com.ecommerce.controller;
import com.ecommerce.dao.UserDao;
import com.ecommerce.model.User;
import com.ecommerce.util.HashUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

public class RegisterServlet extends HttpServlet {
    private UserDao userDao = new UserDao();
    protected void doPost(javax.servlet.http.HttpServletRequest request, javax.servlet.http.HttpServletResponse response) throws ServletException, IOException {
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String phone = request.getParameter("phone");
        if (name==null||email==null||password==null) {
            response.sendRedirect(request.getContextPath()+"/views/register.jsp?error=1");
            return;
        }
        User u = new User();
        u.setName(name); u.setEmail(email); u.setPhone(phone);
        u.setPasswordHash(HashUtil.sha256(password));
        boolean ok = userDao.create(u);
        if (ok) {
            response.sendRedirect(request.getContextPath()+"/views/login.jsp?registered=1");
        } else {
            response.sendRedirect(request.getContextPath()+"/views/register.jsp?error=1");
        }
    }
}
