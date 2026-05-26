package com.carrental.servlet;

import com.carrental.model.Car;
import com.carrental.model.User;
import com.carrental.service.RentalService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/cars")
public class CarListServlet extends HttpServlet {

    private final RentalService rentalService = new RentalService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        // Check login
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("loggedUser") == null) {
            resp.sendRedirect(req.getContextPath() + "/index.html");
            return;
        }

        List<Car> cars = rentalService.getAvailableCars();
        req.setAttribute("cars", cars);
        req.getRequestDispatcher("/cars.jsp").forward(req, resp);
    }
}
