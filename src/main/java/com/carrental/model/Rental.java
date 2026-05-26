package com.carrental.model;

import java.sql.Timestamp;

public class Rental {

    private int id;
    private int userId;
    private int carId;
    private String carName;       // for display
    private String customerName;  // for display
    private int rentalDays;
    private double pricePerDay;
    private double totalBill;
    private Timestamp rentalDate;

    public Rental() {}

    public Rental(int userId, int carId, int rentalDays, double pricePerDay) {
        this.userId      = userId;
        this.carId       = carId;
        this.rentalDays  = rentalDays;
        this.pricePerDay = pricePerDay;
        this.totalBill   = rentalDays * pricePerDay;
    }

    // Getters and Setters
    public int getId()                        { return id; }
    public void setId(int id)                 { this.id = id; }

    public int getUserId()                    { return userId; }
    public void setUserId(int userId)         { this.userId = userId; }

    public int getCarId()                     { return carId; }
    public void setCarId(int carId)           { this.carId = carId; }

    public String getCarName()                { return carName; }
    public void setCarName(String carName)    { this.carName = carName; }

    public String getCustomerName()                       { return customerName; }
    public void setCustomerName(String customerName)      { this.customerName = customerName; }

    public int getRentalDays()                    { return rentalDays; }
    public void setRentalDays(int rentalDays)     { this.rentalDays = rentalDays; }

    public double getPricePerDay()                    { return pricePerDay; }
    public void setPricePerDay(double pricePerDay)    { this.pricePerDay = pricePerDay; }

    public double getTotalBill()                      { return totalBill; }
    public void setTotalBill(double totalBill)        { this.totalBill = totalBill; }

    public Timestamp getRentalDate()                      { return rentalDate; }
    public void setRentalDate(Timestamp rentalDate)       { this.rentalDate = rentalDate; }

    @Override
    public String toString() {
        return "Rental{id=" + id + ", carName='" + carName + "', days=" + rentalDays +
               ", totalBill=" + totalBill + "}";
    }
}
