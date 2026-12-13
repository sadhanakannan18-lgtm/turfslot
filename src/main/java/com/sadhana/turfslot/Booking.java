package com.sadhana.turfslot;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.*;

@Entity
@Table(name = "bookings")
public class Booking {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long turfId;
    private Long playerId;
    private LocalDate bookingDate;
    private LocalTime startTime;
    private BigDecimal amount;
    private Byte active;

    protected Booking() {}

    public Booking(Long turfId, Long playerId, LocalDate date,
                   LocalTime startTime, BigDecimal amount) {
        this.turfId = turfId;
        this.playerId = playerId;
        this.bookingDate = date;
        this.startTime = startTime;
        this.amount = amount;
        this.active = 1;
    }

    public void cancel() { this.active = null; }

    public Long getId() { return id; }
    public Long getTurfId() { return turfId; }
    public LocalDate getBookingDate() { return bookingDate; }
    public LocalTime getStartTime() { return startTime; }
    public BigDecimal getAmount() { return amount; }
    public boolean isCancelled() { return active == null; }
}