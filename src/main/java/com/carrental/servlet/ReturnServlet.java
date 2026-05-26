package com.carrental.servlet;

import com.carrental.dao.CarDAO;
import com.carrental.dao.RentalDAO;
import com.carrental.model.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/return")
public class ReturnServlet extends HttpServlet {

    private final CarDAO    carDAO    = new CarDAO();
    private final RentalDAO rentalDAO = new RentalDAO();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("loggedUser") == null) {
            resp.sendRedirect(req.getContextPath() + "/index.html");
            return;
        }

        try {
            int rentalId = Integer.parseInt(req.getParameter("rentalId"));
            int carId    = Integer.parseInt(req.getParameter("carId"));

            rentalDAO.markReturned(rentalId);  // hide from history
            carDAO.markAvailable(carId);        // show car in dashboard again
        } catch (NumberFormatException e) {
            // ignore bad input
        }

        resp.sendRedirect(req.getContextPath() + "/history");
    }
}
