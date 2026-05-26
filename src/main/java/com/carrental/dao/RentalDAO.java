package com.carrental.dao;

import com.carrental.db.DBConnection;
import com.carrental.model.Rental;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class RentalDAO {

    /**
     * Saves a new rental record and returns the generated rental ID.
     * Returns -1 on failure.
     */
    public int createRental(Rental rental) {
        String sql = "INSERT INTO rentals (user_id, car_id, rental_days, price_per_day, total_bill) " +
                     "VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, rental.getUserId());
            ps.setInt(2, rental.getCarId());
            ps.setInt(3, rental.getRentalDays());
            ps.setDouble(4, rental.getPricePerDay());
            ps.setDouble(5, rental.getTotalBill());

            int rows = ps.executeUpdate();
            if (rows > 0) {
                ResultSet keys = ps.getGeneratedKeys();
                if (keys.next()) {
                    return keys.getInt(1);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1;
    }

    /**
     * Returns all rentals for a specific user (active only).
     */
    public List<Rental> getRentalsByUser(int userId) {
        List<Rental> rentals = new ArrayList<>();
        String sql = "SELECT r.*, CONCAT(c.brand, ' ', c.model) AS car_name, u.full_name AS customer_name " +
                     "FROM rentals r " +
                     "JOIN cars c ON r.car_id = c.id " +
                     "JOIN users u ON r.user_id = u.id " +
                     "WHERE r.user_id = ? AND r.status = 'active' ORDER BY r.rental_date DESC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                rentals.add(mapRow(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return rentals;
    }

    /**
     * Marks a rental as returned.
     */
    public boolean markReturned(int rentalId) {
        String sql = "UPDATE rentals SET status = 'returned' WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, rentalId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    /**
     * Returns all rentals (admin view).
     */
    public List<Rental> getAllRentals() {
        List<Rental> rentals = new ArrayList<>();
        String sql = "SELECT r.*, CONCAT(c.brand, ' ', c.model) AS car_name, u.full_name AS customer_name " +
                     "FROM rentals r " +
                     "JOIN cars c ON r.car_id = c.id " +
                     "JOIN users u ON r.user_id = u.id " +
                     "ORDER BY r.rental_date DESC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                rentals.add(mapRow(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return rentals;
    }

    /**
     * Returns a rental by its ID.
     */
    public Rental getRentalById(int rentalId) {
        String sql = "SELECT r.*, CONCAT(c.brand, ' ', c.model) AS car_name, u.full_name AS customer_name " +
                     "FROM rentals r " +
                     "JOIN cars c ON r.car_id = c.id " +
                     "JOIN users u ON r.user_id = u.id " +
                     "WHERE r.id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, rentalId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return mapRow(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // Maps a ResultSet row to a Rental object
    private Rental mapRow(ResultSet rs) throws SQLException {
        Rental rental = new Rental();
        rental.setId(rs.getInt("id"));
        rental.setUserId(rs.getInt("user_id"));
        rental.setCarId(rs.getInt("car_id"));
        rental.setCarName(rs.getString("car_name"));
        rental.setCustomerName(rs.getString("customer_name"));
        rental.setRentalDays(rs.getInt("rental_days"));
        rental.setPricePerDay(rs.getDouble("price_per_day"));
        rental.setTotalBill(rs.getDouble("total_bill"));
        rental.setRentalDate(rs.getTimestamp("rental_date"));
        return rental;
    }
}
