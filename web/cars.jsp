<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.carrental.model.User" %>
<%@ page import="com.carrental.model.Car" %>
<%@ page import="java.util.List" %>
<%
    User loggedUser = (User) session.getAttribute("loggedUser");
    if (loggedUser == null) {
        response.sendRedirect(request.getContextPath() + "/index.html");
        return;
    }
    List<Car> cars = (List<Car>) request.getAttribute("cars");
    String error = (String) request.getAttribute("error");
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Available Cars - DriveEasy</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>

<!-- Navbar -->
<nav class="navbar">
    <a href="cars" class="logo">Drive<span>Easy</span></a>
    <div class="nav-center">
        <a href="cars" class="nav-link active">🚗 Cars</a>
        <a href="history" class="nav-link">📋 My Rentals</a>
    </div>
    <div class="nav-right">
        <div class="user-avatar"><%= loggedUser.getFullName().substring(0,1).toUpperCase() %></div>
        <span class="user-name"><%= loggedUser.getFullName() %></span>
        <a href="logout" class="btn-logout">Logout</a>
    </div>
</nav>

<!-- Hero Banner -->
<div class="hero-banner">
    <div class="hero-content">
        <h1>Find Your Perfect Ride</h1>
        <p>Choose from our premium fleet of vehicles</p>
    </div>
</div>

<div class="page-container">

    <% if (error != null) { %>
        <div class="alert alert-error"><%= error %></div>
    <% } %>

    <div class="section-header">
        <h2>Available Cars <span class="car-count">(<%= cars != null ? cars.size() : 0 %> available)</span></h2>
    </div>

    <% if (cars == null || cars.isEmpty()) { %>
        <div class="empty-card">
            <div class="empty-icon">🚫</div>
            <h3>No cars available</h3>
            <p>All cars are currently rented. Please check back later.</p>
        </div>
    <% } else { %>
        <div class="car-grid">
            <% for (Car car : cars) {
                String icon = "🚗";
                if ("SUV".equalsIgnoreCase(car.getCategory()))       icon = "🚙";
                if ("Hatchback".equalsIgnoreCase(car.getCategory())) icon = "🚘";
                String badgeClass = "badge-sedan";
                if ("SUV".equalsIgnoreCase(car.getCategory()))        badgeClass = "badge-suv";
                if ("Hatchback".equalsIgnoreCase(car.getCategory()))  badgeClass = "badge-hatchback";
            %>
            <div class="car-card">
                <div class="car-card-header">
                    <div class="car-icon"><%= icon %></div>
                    <h3><%= car.getBrand() %> <%= car.getModel() %></h3>
                    <span class="car-category-badge <%= badgeClass %>"><%= car.getCategory() %></span>
                </div>
                <div class="car-card-body">
                    <div class="car-price">
                        ₹<%= String.format("%,.0f", car.getPricePerDay()) %>
                        <span>/ day</span>
                    </div>
                    <div class="car-status">✅ Available</div>
                    <button class="btn btn-primary btn-book"
                            onclick="openBookingModal(<%= car.getId() %>,
                                     '<%= car.getBrand() %> <%= car.getModel() %>',
                                     <%= car.getPricePerDay() %>)">
                        Book Now
                    </button>
                </div>
            </div>
            <% } %>
        </div>
    <% } %>
</div>

<!-- Booking Modal -->
<div id="booking-modal" class="modal-overlay">
    <div class="modal">
        <div class="modal-header">
            <h2>🚗 Book a Car</h2>
            <button class="modal-close" onclick="closeBookingModal()">✕</button>
        </div>
        <p class="car-info-line" id="modal-car-name"></p>

        <form action="book" method="POST" onsubmit="return validateBookingForm()">
            <input type="hidden" id="booking-car-id" name="carId">
            <input type="hidden" id="booking-price"  name="_price">

            <div class="form-group">
                <label for="booking-days">Number of Days</label>
                <input type="number" id="booking-days" name="days"
                       min="1" max="30" placeholder="e.g. 3"
                       oninput="updateBillPreview()" required>
            </div>

            <div class="bill-preview">
                <div class="bill-row">
                    <span>Rental Days</span>
                    <span id="preview-days">-</span>
                </div>
                <div class="bill-row">
                    <span>Price Per Day</span>
                    <span id="preview-price">-</span>
                </div>
                <div class="bill-row total">
                    <span>Total Bill</span>
                    <span class="amount" id="preview-total">-</span>
                </div>
            </div>

            <div class="modal-actions">
                <button type="button" class="btn btn-outline" onclick="closeBookingModal()">Cancel</button>
                <button type="submit" class="btn btn-primary">Confirm Booking</button>
            </div>
        </form>
    </div>
</div>

<script src="js/main.js"></script>
</body>
</html>
