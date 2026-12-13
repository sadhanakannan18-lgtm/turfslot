package com.sadhana.turfslot;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalTime;

public record TurfRequest(
        @NotBlank @Size(max = 100) String name,
        @NotBlank @Size(max = 150) String location,
        @NotNull @Positive @Digits(integer = 6, fraction = 2) BigDecimal pricePerHour,
        @NotNull LocalTime openTime,
        @NotNull LocalTime closeTime) {}