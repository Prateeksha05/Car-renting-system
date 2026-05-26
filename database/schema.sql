-- Car Rental System Database Schema
CREATE DATABASE IF NOT EXISTS car_rental_db;
USE car_rental_db;

-- Users table for login
CREATE TABLE IF NOT EXISTS users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL,
    full_name VARCHAR(100) NOT NULL,
    email VARCHAR(100),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Cars table
CREATE TABLE IF NOT EXISTS cars (
    id INT AUTO_INCREMENT PRIMARY KEY,
    brand VARCHAR(50) NOT NULL,
    model VARCHAR(50) NOT NULL,
    category VARCHAR(30) NOT NULL,
    price_per_day DECIMAL(10,2) NOT NULL,
    is_available BOOLEAN DEFAULT TRUE,
    image_url VARCHAR(200)
);

-- Rentals table
CREATE TABLE IF NOT EXISTS rentals (
    id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT NOT NULL,
    car_id INT NOT NULL,
    rental_days INT NOT NULL,
    price_per_day DECIMAL(10,2) NOT NULL,
    total_bill DECIMAL(10,2) NOT NULL,
    rental_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id),
    FOREIGN KEY (car_id) REFERENCES cars(id)
);

-- Sample users (password: admin123 and user123 - plain text for simplicity)
INSERT INTO users (username, password, full_name, email) VALUES
('admin', 'admin123', 'Admin User', 'admin@carrental.com'),
('john', 'john123', 'John Doe', 'john@example.com');

-- Sample cars
INSERT INTO cars (brand, model, category, price_per_day, is_available) VALUES
('Toyota', 'Corolla', 'Sedan', 1500.00, TRUE),
('Honda', 'City', 'Sedan', 1400.00, TRUE),
('Hyundai', 'Creta', 'SUV', 2500.00, TRUE),
('Mahindra', 'Scorpio', 'SUV', 2800.00, TRUE),
('Maruti', 'Swift', 'Hatchback', 1000.00, TRUE),
('Tata', 'Nexon', 'SUV', 2200.00, TRUE),
('Ford', 'EcoSport', 'SUV', 2000.00, TRUE),
('Volkswagen', 'Polo', 'Hatchback', 1200.00, TRUE);
