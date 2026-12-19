package com.transport.bus;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin
public class BusController {
    private final BusBookingService service;

    public BusController(BusBookingService service) { this.service = service; }

    @GetMapping("/health")
    public Map<String, String> health() {
        return java.util.Collections.singletonMap("status", "UP");
    }

    @GetMapping("/api/buses")
    public List<Map<String, String>> buses() {
        return Arrays.asList(
            route("BUS-101", "Vijayawada", "Hyderabad", "06:30"),
            route("BUS-102", "Nellore", "Chennai", "08:00"),
            route("BUS-103", "Visakhapatnam", "Vijayawada", "09:15")
        );
    }

    @PostMapping("/api/bookings")
    public ResponseEntity<?> book(@RequestBody BookingRequest request) {
        try {
            return ResponseEntity.status(HttpStatus.CREATED).body(service.book(request));
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.badRequest().body(error(ex.getMessage()));
        }
    }

    private Map<String, String> route(String id, String from, String to, String departure) {
        Map<String, String> m = new java.util.LinkedHashMap<String, String>();
        m.put("id", id); m.put("source", from); m.put("destination", to);
        m.put("departure", departure); return m;
    }

    private Map<String, String> error(String message) {
        return java.util.Collections.singletonMap("error", message);
    }
}
