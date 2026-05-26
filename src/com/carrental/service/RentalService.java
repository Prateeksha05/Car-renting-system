package com.carrental.service;

import com.carrental.dao.CarDAO;
import com.carrental.dao.RentalDAO;
import com.carrental.model.Car;
import com.carrental.model.Rental;

import java.util.List;

public class RentalService {

    private final CarDAO    carDAO    = new CarDAO();
    private final RentalDAO rentalDAO = new RentalDAO();

    /**
     * Returns all available cars.
     */
    public List<Car> getAvailableCars() {
        return carDAO.getAvailableCars();
    }

    /**
     * Books a car for a user.
     * Returns the Rental object with bill details, or null on failure.
     */
    public Rental bookCar(int userId, int carId, int days) {
        if (days <= 0) return null;

        Car car = carDAO.getCarById(carId);
        if (car == null || !car.isAvailable()) return null;

        Rental rental = new Rental(userId, carId, days, car.getPricePerDay());
        rental.setCarName(car.getDisplayName());

        int rentalId = rentalDAO.createRental(rental);
        if (rentalId > 0) {
            rental.setId(rentalId);
            carDAO.markUnavailable(carId); // mark car as rented
            return rental;
        }
        return null;
    }

    /**
     * Calculates the bill without booking (preview).
     */
    public double calculateBill(int carId, int days) {
        Car car = carDAO.getCarById(carId);
        if (car == null || days <= 0) return 0;
        return car.getPricePerDay() * days;
    }

    /**
     * Returns rental history for a user.
     */
    public List<Rental> getUserRentals(int userId) {
        return rentalDAO.getRentalsByUser(userId);
    }

    /**
     * Returns all rentals (admin).
     */
    public List<Rental> getAllRentals() {
        return rentalDAO.getAllRentals();
    }

    /**
     * Returns a rental by ID.
     */
    public Rental getRentalById(int rentalId) {
        return rentalDAO.getRentalById(rentalId);
    }
}
