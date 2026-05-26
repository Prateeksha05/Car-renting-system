<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.carrental.model.User" %>
<%@ page import="com.carrental.model.Rental" %>
<%@ page import="java.text.SimpleDateFormat" %>
<%
    User loggedUser = (User) session.getAttribute("loggedUser");
    if (loggedUser == null) { response.sendRedirect(request.getContextPath() + "/index.html"); return; }
    Rental rental = (Rental) request.getAttribute("rental");
    if (rental == null)     { response.sendRedirect(request.getContextPath() + "/cars"); return; }
    SimpleDateFormat sdf = new SimpleDateFormat("dd MMM yyyy, hh:mm a");
    String rentalDateStr = rental.getRentalDate() != null ? sdf.format(rental.getRentalDate()) : "Just now";
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Booking Confirmed - DriveEasy</title>
    <link rel="stylesheet" href="css/style.css">
    <style>
        @media print { .navbar, .bill-actions, .no-print { display: none; } body { background: white; } }
    </style>
</head>
<body>

<nav class="navbar">
    <a href="cars" class="logo">Drive<span>Easy</span></a>
    <div class="nav-center">
        <a href="cars" class="nav-link">🚗 Cars</a>
        <a href="history" class="nav-link">📋 My Rentals</a>
    </div>
    <div class="nav-right">
        <div class="user-avatar"><%= loggedUser.getFullName().substring(0,1).toUpperCase() %></div>
        <span class="user-name"><%= loggedUser.getFullName() %></span>
        <a href="logout" class="btn-logout">Logout</a>
    </div>
</nav>

<div class="bill-page">
    <div class="bill-wrapper">

        <!-- Success Header -->
        <div class="bill-success-header">
            <div class="success-circle">✓</div>
            <h2>Booking Confirmed!</h2>
            <p>Booking ID: <strong>#<%= rental.getId() %></strong></p>
        </div>

        <!-- Receipt -->
        <div class="receipt">
            <div class="receipt-header">
                <span class="receipt-title">🧾 Rental Receipt</span>
                <span class="receipt-date"><%= rentalDateStr %></span>
            </div>

            <div class="receipt-section">
                <div class="receipt-label">CUSTOMER</div>
                <div class="receipt-row">
                    <span>Name</span><span><%= rental.getCustomerName() %></span>
                </div>
                <div class="receipt-row">
                    <span>Username</span><span><%= loggedUser.getUsername() %></span>
                </div>
            </div>

            <div class="receipt-section">
                <div class="receipt-label">CAR DETAILS</div>
                <div class="receipt-row">
                    <span>Vehicle</span><span><strong><%= rental.getCarName() %></strong></span>
                </div>
                <div class="receipt-row">
                    <span>Rental Period</span><span><%= rental.getRentalDays() %> day(s)</span>
                </div>
                <div class="receipt-row">
                    <span>Rate</span><span>₹<%= String.format("%,.2f", rental.getPricePerDay()) %>/day</span>
                </div>
            </div>

            <div class="receipt-total">
                <span>Total Amount</span>
                <span class="receipt-total-amount">₹<%= String.format("%,.2f", rental.getTotalBill()) %></span>
            </div>
        </div>

        <!-- Actions -->
        <div class="bill-actions">
            <button class="btn btn-outline no-print" onclick="printBill()">🖨️ Print</button>
            <a href="history" class="btn btn-secondary">📋 My Rentals</a>
            <a href="cars" class="btn btn-primary">🚗 Rent Another</a>
        </div>

    </div>
</div>

<script src="js/main.js"></script>
</body>
</html>
