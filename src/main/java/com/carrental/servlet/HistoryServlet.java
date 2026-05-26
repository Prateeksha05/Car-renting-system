package com.carrental.servlet;

import com.carrental.model.Rental;
import com.carrental.model.User;
import com.carrental.service.RentalService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/history")
public class HistoryServlet extends HttpServlet {

    private final RentalService rentalService = new RentalService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("loggedUser") == null) {
            resp.sendRedirect(req.getContextPath() + "/index.html");
            return;
        }

        User user = (User) session.getAttribute("loggedUser");
        List<Rental> rentals = rentalService.getUserRentals(user.getId());

        req.setAttribute("rentals", rentals);
        req.setAttribute("user", user);
        req.getRequestDispatcher("/history.jsp").forward(req, resp);
    }
}
