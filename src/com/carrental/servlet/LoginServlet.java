package com.carrental.servlet;

import com.carrental.model.User;
import com.carrental.service.UserService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private final UserService userService = new UserService();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String username = req.getParameter("username");
        String password = req.getParameter("password");

        User user = userService.login(username, password);

        if (user != null) {
            // Store user in session
            HttpSession session = req.getSession();
            session.setAttribute("loggedUser", user);
            resp.sendRedirect(req.getContextPath() + "/cars");
        } else {
            req.setAttribute("error", "Invalid username or password.");
            req.getRequestDispatcher("/index.html").forward(req, resp);
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        resp.sendRedirect(req.getContextPath() + "/index.html");
    }
}
