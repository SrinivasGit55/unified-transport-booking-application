CREATE DATABASE IF NOT EXISTS bus_booking;
USE bus_booking;

CREATE TABLE IF NOT EXISTS bus_bookings (
    id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    customer_name VARCHAR(120) NOT NULL,
    source_city VARCHAR(120) NOT NULL,
    destination_city VARCHAR(120) NOT NULL,
    journey_date DATE NOT NULL,
    seats INT NOT NULL,
    status VARCHAR(20) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CHECK (seats BETWEEN 1 AND 6)
);
