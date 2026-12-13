package com.sadhana.turfslot;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingRepository extends JpaRepository<Booking, Long> {
    List<Booking> findByPlayerId(Long playerId);
    Optional<Booking> findByIdAndPlayerId(Long id, Long playerId);
    List<Booking> findByTurfIdAndBookingDateAndActive(Long turfId, LocalDate bookingDate, Byte active);
}
