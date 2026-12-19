package com.transport.bus;

import java.util.concurrent.atomic.AtomicLong;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

@Service
public class BusBookingService {
    private final JdbcTemplate jdbcTemplate;
    private final boolean databaseEnabled;
    private final AtomicLong sequence = new AtomicLong(1000);

    public BusBookingService(JdbcTemplate jdbcTemplate,
            @Value("${app.database.enabled:false}") boolean databaseEnabled) {
        this.jdbcTemplate = jdbcTemplate;
        this.databaseEnabled = databaseEnabled;
    }

    public BookingResponse book(BookingRequest request) {
        validate(request);
        long id;
        if (databaseEnabled) {
            org.springframework.jdbc.core.PreparedStatementCreator creator = connection -> {
                java.sql.PreparedStatement ps = connection.prepareStatement(
                    "INSERT INTO bus_bookings (customer_name, source_city, destination_city, journey_date, seats, status) VALUES (?, ?, ?, ?, ?, 'CONFIRMED')",
                    java.sql.Statement.RETURN_GENERATED_KEYS);
                ps.setString(1, request.getCustomerName().trim());
                ps.setString(2, request.getSource().trim());
                ps.setString(3, request.getDestination().trim());
                ps.setDate(4, java.sql.Date.valueOf(request.getJourneyDate()));
                ps.setInt(5, request.getSeats());
                return ps;
            };
            org.springframework.jdbc.support.GeneratedKeyHolder keys = new org.springframework.jdbc.support.GeneratedKeyHolder();
            jdbcTemplate.update(creator, keys);
            id = keys.getKey().longValue();
        } else {
            id = sequence.incrementAndGet();
        }
        return new BookingResponse(id, request.getCustomerName().trim(),
            request.getSource().trim(), request.getDestination().trim(),
            request.getJourneyDate(), request.getSeats());
    }

    private void validate(BookingRequest r) {
        if (r == null || blank(r.getCustomerName()) || blank(r.getSource()) ||
            blank(r.getDestination()) || blank(r.getJourneyDate()) ||
            r.getSeats() == null || r.getSeats() < 1 || r.getSeats() > 6) {
            throw new IllegalArgumentException(
                "Provide customerName, source, destination, journeyDate and seats (1-6).");
        }
        if (r.getSource().trim().equalsIgnoreCase(r.getDestination().trim())) {
            throw new IllegalArgumentException("Source and destination must be different.");
        }
        try {
            java.time.LocalDate.parse(r.getJourneyDate());
        } catch (java.time.DateTimeException ex) {
            throw new IllegalArgumentException("journeyDate must use YYYY-MM-DD format.");
        }
    }

    private boolean blank(String value) {
        return value == null || value.trim().isEmpty();
    }
}
