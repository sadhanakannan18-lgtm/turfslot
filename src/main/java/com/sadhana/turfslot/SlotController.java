package com.sadhana.turfslot;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import org.springframework.web.bind.annotation.*;

@RestController
public class SlotController {
    private final BookingRepository bookings;

    public SlotController(BookingRepository bookings) {
        this.bookings = bookings;
    }

    // Booked start times for one turf on one day
    @GetMapping("/api/turfs/{id}/slots")
    public List<LocalTime> booked(@PathVariable Long id, @RequestParam LocalDate date) {
        return bookings.findByTurfIdAndBookingDateAndActive(id, date, (byte) 1)
                .stream().map(Booking::getStartTime).toList();
    }
}
