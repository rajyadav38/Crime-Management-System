-- Create the database
CREATE DATABASE crime_db;

-- Use the database
USE crime_db;

-- Create user login table
CREATE TABLE users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL,
    password VARCHAR(50) NOT NULL
);

-- Insert one default admin user
INSERT INTO users (username, password) VALUES ('admin', 'admin123');

-- Create criminals table
CREATE TABLE criminals (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    age INT NOT NULL,
    crime_type VARCHAR(100),
    address VARCHAR(200)
);
