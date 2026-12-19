package com.transport.bus;

import org.junit.jupiter.api.Test;
import org.springframework.jdbc.core.JdbcTemplate;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class BusBookingServiceTest {
    private final JdbcTemplate jdbc = mock(JdbcTemplate.class);
    private final BusBookingService service = new BusBookingService(jdbc, false);

    @Test
    void createsBookingForValidJourney() {
        BookingRequest r = request("Vijayawada", "Hyderabad");
        BookingResponse response = service.book(r);
        assertEquals("BUS", response.getService());
        assertEquals("CONFIRMED", response.getStatus());
        assertEquals("Vijayawada", response.getSource());
    }

    @Test
    void rejectsBlankSource() {
        assertThrows(IllegalArgumentException.class,
            () -> service.book(request("  ", "Hyderabad")));
    }

    @Test
    void rejectsSameSourceAndDestination() {
        assertThrows(IllegalArgumentException.class,
            () -> service.book(request("Nellore", "Nellore")));
    }

    @Test
    void rejectsInvalidSeatCount() {
        BookingRequest r = request("Nellore", "Chennai");
        r.setSeats(0);
        assertThrows(IllegalArgumentException.class, () -> service.book(r));
    }

    private BookingRequest request(String from, String to) {
        BookingRequest r = new BookingRequest();
        r.setCustomerName("Test User"); r.setSource(from); r.setDestination(to);
        r.setJourneyDate("2027-01-15"); r.setSeats(2);
        return r;
    }
}
