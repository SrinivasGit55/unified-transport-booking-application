CREATE TABLE IF NOT EXISTS train_bookings (
    id SERIAL PRIMARY KEY,
    customer_name VARCHAR(120) NOT NULL,
    source VARCHAR(120) NOT NULL,
    destination VARCHAR(120) NOT NULL,
    journey_date DATE NOT NULL,
    seats INTEGER NOT NULL CHECK (seats BETWEEN 1 AND 6),
    status VARCHAR(20) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
