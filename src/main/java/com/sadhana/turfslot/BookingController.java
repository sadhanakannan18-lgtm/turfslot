package com.sadhana.turfslot;

import jakarta.validation.Valid;
import java.security.Principal;
import java.time.*;
import java.util.List;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {
    private final BookingRepository bookings;
    private final TurfRepository turfs;
    private final UserRepository users;

    public BookingController(BookingRepository bookings,
                             TurfRepository turfs, UserRepository users) {
        this.bookings = bookings;
        this.turfs = turfs;
        this.users = users;
    }

    private Long userId(Principal p) {
        return users.findByEmail(p.getName()).orElseThrow().getId();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Booking book(@Valid @RequestBody BookingRequest r, Principal p) {
        Turf turf = turfs.findById(r.turfId()).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND));
        LocalTime start = r.startTime();
        if (start.getMinute() != 0 || start.getSecond() != 0
                || start.isBefore(turf.getOpenTime())
                || start.isAfter(turf.getCloseTime().minusHours(1))
                || LocalDateTime.of(r.date(), start).isBefore(LocalDateTime.now())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid slot");
        }
        try {
            return bookings.saveAndFlush(new Booking(turf.getId(), userId(p),
                    r.date(), start, turf.getPricePerHour()));
        } catch (DataIntegrityViolationException e) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Slot already booked");
        }
    }

    @GetMapping("/mine")
    public List<Booking> mine(Principal p) {
        return bookings.findByPlayerId(userId(p));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void cancel(@PathVariable Long id, Principal p) {
        Booking b = bookings.findByIdAndPlayerId(id, userId(p)).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND));
        b.cancel();
        bookings.save(b);
    }
}