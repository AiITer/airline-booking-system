package com.aiter.airlinebooking.flight;

import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.aiter.airlinebooking.flight.dto.CreateScheduledFlightRequest;
import com.aiter.airlinebooking.flight.dto.ScheduledFlightResponse;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/flights")
public class ScheduledFlightController {

    private final ScheduledFlightService scheduledFlightService;

    public ScheduledFlightController(
            ScheduledFlightService scheduledFlightService) {
        this.scheduledFlightService = scheduledFlightService;
    }

    @PostMapping
    public ResponseEntity<ScheduledFlightResponse> createScheduledFlight(
            @Valid @RequestBody CreateScheduledFlightRequest request) {

        ScheduledFlight flight = scheduledFlightService.createScheduledFlight(request);

        ScheduledFlightResponse response = ScheduledFlightResponse.from(flight);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ScheduledFlightResponse> getScheduledFlight(
            @PathVariable Long id) {

        Optional<ScheduledFlight> flight = scheduledFlightService.findScheduledFlight(id);

        if (flight.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        ScheduledFlightResponse response = ScheduledFlightResponse.from(flight.get());

        return ResponseEntity.ok(response);
    }
}