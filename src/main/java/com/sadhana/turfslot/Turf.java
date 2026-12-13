package com.sadhana.turfslot;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalTime;

@Entity
@Table(name = "turfs")
public class Turf {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long ownerId;
    private String name;
    private String location;
    private BigDecimal pricePerHour;
    private LocalTime openTime;
    private LocalTime closeTime;

    protected Turf() {}

    public Turf(Long ownerId, String name, String location,
                BigDecimal pricePerHour, LocalTime openTime, LocalTime closeTime) {
        this.ownerId = ownerId;
        this.name = name;
        this.location = location;
        this.pricePerHour = pricePerHour;
        this.openTime = openTime;
        this.closeTime = closeTime;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getLocation() { return location; }
    public BigDecimal getPricePerHour() { return pricePerHour; }
    public LocalTime getOpenTime() { return openTime; }
    public LocalTime getCloseTime() { return closeTime; }
}