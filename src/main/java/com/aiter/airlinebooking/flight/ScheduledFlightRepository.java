package com.aiter.airlinebooking.flight;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ScheduledFlightRepository
        extends JpaRepository<ScheduledFlight, Long> {

    List<ScheduledFlight> findByOriginAndDestinationAndDepartureTimeBetween(
            String origin,
            String destination,
            LocalDateTime start,
            LocalDateTime end);
}