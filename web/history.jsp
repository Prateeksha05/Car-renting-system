<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.carrental.model.User" %>
<%@ page import="com.carrental.model.Rental" %>
<%@ page import="java.util.List" %>
<%@ page import="java.text.SimpleDateFormat" %>
<%
    User loggedUser = (User) session.getAttribute("loggedUser");
    if (loggedUser == null) {
        response.sendRedirect(request.getContextPath() + "/index.html");
        return;
    }
    List<Rental> rentals = (List<Rental>) request.getAttribute("rentals");
    SimpleDateFormat sdf = new SimpleDateFormat("dd MMM yyyy");
    double grandTotal = 0;
    if (rentals != null) for (Rental r : rentals) grandTotal += r.getTotalBill();
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>My Rentals - DriveEasy</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>

<!-- Navbar -->
<nav class="navbar">
    <a href="cars" class="logo">Drive<span>Easy</span></a>
    <div class="nav-center">
        <a href="cars" class="nav-link">🚗 Cars</a>
        <a href="history" class="nav-link active">📋 My Rentals</a>
    </div>
    <div class="nav-right">
        <div class="user-avatar"><%= loggedUser.getFullName().substring(0,1).toUpperCase() %></div>
        <span class="user-name"><%= loggedUser.getFullName() %></span>
        <a href="logout" class="btn-logout">Logout</a>
    </div>
</nav>

<div class="page-container">
    <div class="section-header">
        <h2>My Rental History</h2>
        <a href="cars" class="btn btn-primary btn-sm">+ Book a Car</a>
    </div>

    <% if (rentals != null && !rentals.isEmpty()) { %>
    <!-- Stats Cards -->
    <div class="stats-row">
        <div class="stat-card">
            <div class="stat-icon">🚗</div>
            <div class="stat-value"><%= rentals.size() %></div>
            <div class="stat-label">Total Bookings</div>
        </div>
        <div class="stat-card">
            <div class="stat-icon">💰</div>
            <div class="stat-value">₹<%= String.format("%,.0f", grandTotal) %></div>
            <div class="stat-label">Total Spent</div>
        </div>
        <div class="stat-card">
            <div class="stat-icon">📅</div>
            <div class="stat-value">
                <% int totalDays = 0; for (Rental r : rentals) totalDays += r.getRentalDays(); %>
                <%= totalDays %>
            </div>
            <div class="stat-label">Total Days Rented</div>
        </div>
    </div>
    <% } %>

    <% if (rentals == null || rentals.isEmpty()) { %>
        <div class="empty-card">
            <div class="empty-icon">📋</div>
            <h3>No rentals yet</h3>
            <p>You haven't booked any cars yet.</p>
            <a href="cars" class="btn btn-primary" style="width:auto; padding: 12px 30px;">Browse Cars</a>
        </div>
    <% } else { %>
        <div class="table-card">
            <table class="data-table">
                <thead>
                    <tr>
                        <th>#</th>
                        <th>Car</th>
                        <th>Days</th>
                        <th>Price/Day</th>
                        <th>Total Bill</th>
                        <th>Date</th>
                        <th>Action</th>
                    </tr>
                </thead>
                <tbody>
                    <% int sno = 1; for (Rental r : rentals) { %>
                    <tr>
                        <td><span class="row-num"><%= sno++ %></span></td>
                        <td>
                            <div class="car-name-cell">
                                <span class="car-dot">🚗</span>
                                <strong><%= r.getCarName() %></strong>
                            </div>
                        </td>
                        <td><span class="days-badge"><%= r.getRentalDays() %> days</span></td>
                        <td>₹<%= String.format("%,.0f", r.getPricePerDay()) %></td>
                        <td><span class="total-amount">₹<%= String.format("%,.2f", r.getTotalBill()) %></span></td>
                        <td><%= r.getRentalDate() != null ? sdf.format(r.getRentalDate()) : "N/A" %></td>
                        <td>
                            <form action="return" method="POST" style="display:inline;"
                                  onsubmit="return confirm('Return this car?')">
                                <input type="hidden" name="rentalId" value="<%= r.getId() %>">
                                <input type="hidden" name="carId"    value="<%= r.getCarId() %>">
                                <button type="submit" class="btn-return">↩ Return</button>
                            </form>
                        </td>
                    </tr>
                    <% } %>
                </tbody>
            </table>
        </div>
    <% } %>
</div>

<script src="js/main.js"></script>
</body>
</html>
