package com.carrental.servlet;

import com.carrental.model.Rental;
import com.carrental.model.User;
import com.carrental.service.RentalService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/book")
public class BookingServlet extends HttpServlet {

    private final RentalService rentalService = new RentalService();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        // Check login
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("loggedUser") == null) {
            resp.sendRedirect(req.getContextPath() + "/index.html");
            return;
        }

        User user = (User) session.getAttribute("loggedUser");

        try {
            int carId = Integer.parseInt(req.getParameter("carId"));
            int days  = Integer.parseInt(req.getParameter("days"));

            Rental rental = rentalService.bookCar(user.getId(), carId, days);

            if (rental != null) {
                rental.setCustomerName(user.getFullName());
                req.setAttribute("rental", rental);
                req.setAttribute("user", user);
                req.getRequestDispatcher("/bill.jsp").forward(req, resp);
            } else {
                req.setAttribute("error", "Booking failed. Car may no longer be available.");
                req.getRequestDispatcher("/cars.jsp").forward(req, resp);
            }
        } catch (NumberFormatException e) {
            resp.sendRedirect(req.getContextPath() + "/cars");
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        resp.sendRedirect(req.getContextPath() + "/cars");
    }
}
