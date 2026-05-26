# 🚗 DriveEasy - Car Rental System

A simple car rental web application built with Java (OOP), Servlets, JSP, HTML/CSS/JS, and MySQL via JDBC.

---

## Features

- **Login / Register** — session-based authentication
- **Browse Cars** — view all available cars with category and price
- **Book a Car** — select a car, enter number of days, see live bill preview
- **Bill Page** — full booking confirmation with printable bill
- **Rental History** — view all past bookings with total spent

---

## Project Structure

```
CarRentalSystem/
├── database/
│   └── schema.sql              ← Run this first in MySQL
├── src/com/carrental/
│   ├── db/DBConnection.java    ← JDBC connection
│   ├── model/                  ← User, Car, Rental (OOP models)
│   ├── dao/                    ← Database access (UserDAO, CarDAO, RentalDAO)
│   ├── service/                ← Business logic (UserService, RentalService)
│   └── servlet/                ← HTTP handlers (Login, Register, Cars, Book, History, Logout)
├── web/
│   ├── index.html              ← Login / Register page
│   ├── cars.jsp                ← Car listing + booking modal
│   ├── bill.jsp                ← Booking confirmation & bill
│   ├── history.jsp             ← Rental history
│   ├── css/style.css
│   ├── js/main.js
│   └── WEB-INF/web.xml
└── pom.xml                     ← Maven build file
```

---

## Setup Instructions

### 1. Database Setup

Open MySQL and run:
```sql
source /path/to/CarRentalSystem/database/schema.sql
```

### 2. Configure DB Connection

Edit `src/com/carrental/db/DBConnection.java`:
```java
private static final String PASSWORD = "your_mysql_password";
```

### 3. Build & Deploy

**Using Maven:**
```bash
mvn clean package
```
Copy the generated `target/CarRentalSystem.war` to your Tomcat `webapps/` folder.

**Or import directly into Eclipse/IntelliJ** as a Maven project and run on Tomcat.

### 4. Access the App

Open: `http://localhost:8080/CarRentalSystem`

---

## Demo Credentials

| Username | Password |
|----------|----------|
| john     | john123  |
| admin    | admin123 |

---

## Tech Stack

| Layer      | Technology              |
|------------|-------------------------|
| Frontend   | HTML5, CSS3, JavaScript |
| Backend    | Java Servlets, JSP      |
| Database   | MySQL                   |
| DB Access  | JDBC                    |
| Build      | Maven                   |
| Server     | Apache Tomcat 9+        |
