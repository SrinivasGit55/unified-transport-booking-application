package com.transport.bus;

public class BookingResponse {
    private final long bookingId;
    private final String service;
    private final String customerName;
    private final String source;
    private final String destination;
    private final String journeyDate;
    private final int seats;
    private final String status;

    public BookingResponse(long bookingId, String customerName, String source,
                           String destination, String journeyDate, int seats) {
        this.bookingId = bookingId;
        this.service = "BUS";
        this.customerName = customerName;
        this.source = source;
        this.destination = destination;
        this.journeyDate = journeyDate;
        this.seats = seats;
        this.status = "CONFIRMED";
    }

    public long getBookingId() { return bookingId; }
    public String getService() { return service; }
    public String getCustomerName() { return customerName; }
    public String getSource() { return source; }
    public String getDestination() { return destination; }
    public String getJourneyDate() { return journeyDate; }
    public int getSeats() { return seats; }
    public String getStatus() { return status; }
}
