 Cab Booking System (Java + MySQL)

 
 Project Overview
This is a desktop-based Cab Booking System developed using Java Swing and MySQL. The application allows users to register, log in, select travel locations within Kerala, and automatically calculate fare based on distance.
The system uses JDBC (Java Database Connectivity) to connect the frontend (Java GUI) with the backend (MySQL database).

 Developed By

Meera Mumthas-24ubc246
Angel shaji-24ubc214

 Problem Statement
Traditional cab booking methods can be inefficient and time-consuming. This project simulates an Uber-like booking system where users can:
Create an account
Log in securely
Select starting and destination locations
Automatically calculate distance and fare
Store booking records in a database

 Features

User Registration
 User Login Authentication
 Kerala City Selection (Dropdown Menu)
Automatic Distance & Fare Calculation
 MySQL Database Storage
 Interactive GUI using Java Swing
 JDBC Integration
 
 Technologies Used
Java (Core Java)
Java Swing (GUI)
MySQL (Database)
JDK 
MySQL Workbench
VS Code / Eclipse
 Database Setup
Step 1: Create Database

Open MySQL Workbench and run:

CREATE DATABASE cabbooking;
USE cabbooking;

Step 2: Create Tables
CREATE TABLE users (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(50),
    phone VARCHAR(15),
    password VARCHAR(50)
);

CREATE TABLE booking (
    id INT PRIMARY KEY AUTO_INCREMENT,
    user_id INT,
    start_location VARCHAR(50),
    destination VARCHAR(50),
    distance DOUBLE,
    fare DOUBLE,
    booking_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

🔌 Database Connection

The project connects using:

jdbc:mysql://localhost:3306/cabbooking


Make sure to update your MySQL password inside:

DBConnection.java

"root",
"your_password_here"

 How to Run the Project
 Add MySQL Connector

Download MySQL Connector J and add the .jar file to your project build path.

 Compile the Project

Open terminal inside project folder:

javac *.java

 Run the Application
java CabBookingGUI

 Application Flow

User enters Name, Phone, Password.

User registers.

User logs in.

Selects:

Starting Point

Destination

System:

Calculates distance

Calculates fare (₹12 per km)

Stores booking in database

Booking confirmation popup appears.

 Sample Test Case
Input:

Phone: 9876543210

Password: 1234

From: Kochi

To: Trivandrum

Output:

Distance: 200 km

Fare: ₹2400

Booking stored successfully in database

 Database Verification

To check stored data:

SELECT * FROM users;
SELECT * FROM booking;

 Learning Outcomes

Understanding GUI development using Swing

Implementing JDBC connectivity

Handling user authentication

Performing database operations (INSERT, SELECT)

Structuring Java classes using DAO pattern

 Future Improvements

Add Cab Types (Mini / Sedan / SUV)

Add Payment Gateway Integration

Add Booking History Page

Improve UI Design with Background Images

Convert to Web Application

Project Structure
CabBookingGUI.java
UserDAO.java
BookingDAO.java
DBConnection.java
README.md

Conclusion

This project demonstrates a simple full-stack desktop application using Java and MySQL, implementing authentication, dynamic fare calculation, and persistent booking management.
