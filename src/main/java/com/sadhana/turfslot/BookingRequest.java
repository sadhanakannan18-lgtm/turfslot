package com.sadhana.turfslot;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import java.time.LocalTime;

public record BookingRequest(
        @NotNull Long turfId,
        @NotNull LocalDate date,
        @NotNull LocalTime startTime) {}