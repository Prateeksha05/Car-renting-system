package com.carrental.model;

public class Car {

    private int id;
    private String brand;
    private String model;
    private String category;
    private double pricePerDay;
    private boolean available;

    public Car() {}

    public Car(int id, String brand, String model, String category, double pricePerDay, boolean available) {
        this.id          = id;
        this.brand       = brand;
        this.model       = model;
        this.category    = category;
        this.pricePerDay = pricePerDay;
        this.available   = available;
    }

    // Getters and Setters
    public int getId()                        { return id; }
    public void setId(int id)                 { this.id = id; }

    public String getBrand()                  { return brand; }
    public void setBrand(String brand)        { this.brand = brand; }

    public String getModel()                  { return model; }
    public void setModel(String model)        { this.model = model; }

    public String getCategory()               { return category; }
    public void setCategory(String category)  { this.category = category; }

    public double getPricePerDay()                    { return pricePerDay; }
    public void setPricePerDay(double pricePerDay)    { this.pricePerDay = pricePerDay; }

    public boolean isAvailable()                      { return available; }
    public void setAvailable(boolean available)       { this.available = available; }

    public String getDisplayName() {
        return brand + " " + model;
    }

    @Override
    public String toString() {
        return "Car{id=" + id + ", brand='" + brand + "', model='" + model +
               "', category='" + category + "', pricePerDay=" + pricePerDay +
               ", available=" + available + "}";
    }
}
