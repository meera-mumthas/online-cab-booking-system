CREATE DATABASE uberdb;

USE uberdb;

CREATE TABLE users (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100),
    phone VARCHAR(20),
    password VARCHAR(100)
);

CREATE TABLE rides (
    id INT PRIMARY KEY AUTO_INCREMENT,
    user_id INT,
    pickup VARCHAR(100),
    drop_location VARCHAR(100),
    fare DOUBLE,
    status VARCHAR(50),
    FOREIGN KEY (user_id) REFERENCES users(id)
);
