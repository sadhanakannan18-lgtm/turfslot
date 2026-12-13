package com.sadhana.turfslot;

import jakarta.validation.Valid;
import java.security.Principal;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/turfs")
public class TurfController {
    private final TurfRepository turfs;
    private final UserRepository users;

    public TurfController(TurfRepository turfs, UserRepository users) {
        this.turfs = turfs;
        this.users = users;
    }

    @GetMapping
    public List<Turf> all() {
        return turfs.findAll();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Turf add(@Valid @RequestBody TurfRequest r, Principal principal) {
        if (!r.closeTime().isAfter(r.openTime())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Closing time must be after opening time");
        }
        Long ownerId = users.findByEmail(principal.getName()).orElseThrow().getId();
        return turfs.save(new Turf(ownerId, r.name(), r.location(),
                r.pricePerHour(), r.openTime(), r.closeTime()));
    }
}