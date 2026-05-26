package com.carrental.servlet;

import com.carrental.service.UserService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    private final UserService userService = new UserService();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String username = req.getParameter("username");
        String password = req.getParameter("password");
        String fullName = req.getParameter("fullName");
        String email    = req.getParameter("email");

        String result = userService.register(username, password, fullName, email);

        if ("SUCCESS".equals(result)) {
            resp.sendRedirect(req.getContextPath() + "/index.html?registered=true");
        } else {
            resp.sendRedirect(req.getContextPath() + "/index.html?error=" +
                              java.net.URLEncoder.encode(result, "UTF-8"));
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        resp.sendRedirect(req.getContextPath() + "/index.html");
    }
}
