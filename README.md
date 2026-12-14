# 🚗 Car Rental Management System

A Java-based Car Rental Management System developed using Java Swing, JDBC, and PostgreSQL. The application allows customers to browse available vehicles, rent cars, manage their rentals, and return vehicles, while administrators manage the company's fleet, customers, and rental operations.

## 📌 Project Overview

The Car Rental Management System is designed to simplify vehicle rental operations through a desktop-based application.

The system follows a role-based approach with two types of users:

- **Admin:** Manages company vehicles, customer accounts, rental records, and reports.
- **Customer:** Registers, logs in, browses available cars, rents vehicles, views rental history, and returns rented vehicles.

## ✨ Features

### 👤 Customer Features
- Customer registration and login.
- Browse available rental vehicles.
- Rent cars based on rental duration.
- Automatic rental cost calculation.
- View personal rental history.
- Return rented vehicles.
- Manage profile information.
- Change account password.

### 🛠️ Admin Features
- Secure admin login.
- Admin dashboard.
- Manage company vehicle fleet.
- Manage customer accounts.
- View and manage rental records.
- Generate and view rental reports.
- Update admin account information.
- Change admin password.

## 💻 Technology Stack

| Technology | Purpose |
|---|---|
| Java | Core application development |
| Java Swing | Desktop user interface |
| JDBC | Database connectivity |
| PostgreSQL | Database management |
| IntelliJ IDEA | Development environment |
| Git & GitHub | Version control |

## 🏗️ Project Structure

```text
CarRentalSystem/
│
├── src/
│   └── CarRentalSystem/
│       ├── DAO_Layer/
│       ├── Database/
│       ├── Model_Layer/
│       ├── Session/
│       └── UI_Layer/
│
└── Main.java
```

### Architecture

The project follows a layered structure:

- **UI Layer:** Handles application screens and user interactions.
- **DAO Layer:** Handles database operations using JDBC.
- **Model Layer:** Represents application entities such as vehicles.
- **Database Layer:** Manages PostgreSQL connectivity.
- **Session Layer:** Maintains logged-in user session information.

## 🗄️ Database

The application uses PostgreSQL to store and manage:

- Customer and administrator information.
- Vehicle details and availability.
- Rental transactions.
- Rental status and return information.

## ⚙️ Setup and Installation

### Prerequisites
- Java Development Kit (JDK).
- IntelliJ IDEA or another Java IDE.
- PostgreSQL.
- PostgreSQL JDBC Driver.

### Steps

1. Clone the repository:

```bash
git clone https://github.com/SalemS16/java-car-rental-marketplace.git
```

2. Open the project in IntelliJ IDEA.

3. Create a PostgreSQL database named:

```sql
CREATE DATABASE car_rental;
```

4. Configure your PostgreSQL connection details in `DBConnection.java`.

5. Ensure the PostgreSQL JDBC driver is added to the project dependencies.

6. Configure the required database tables.

7. Run the application using `Main.java`.

## 🎯 Project Objective

The objective of this project is to develop a user-friendly desktop application that simplifies car rental operations, improves vehicle management, and provides an organized platform for administrators and customers.

## 👨‍💻 Developer

**Salem Saudagar**

GitHub: [SalemS16](https://github.com/SalemS16)

---

*Developed as a Java-based desktop application using Java Swing, JDBC, and PostgreSQL.*
