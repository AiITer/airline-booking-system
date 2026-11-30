package com.aiter.airlinebooking.flight;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.aiter.airlinebooking.flight.dto.CreateScheduledFlightRequest;

@Service
public class ScheduledFlightService {

    private final ScheduledFlightRepository scheduledFlightRepository;

    public ScheduledFlightService(
            ScheduledFlightRepository scheduledFlightRepository) {
        this.scheduledFlightRepository = scheduledFlightRepository;
    }

    public Optional<ScheduledFlight> findScheduledFlight(Long id) {
        return scheduledFlightRepository.findById(id);
    }

    public ScheduledFlight createScheduledFlight(
            CreateScheduledFlightRequest request) {

        ScheduledFlight flight = ScheduledFlight.create(
                request.getFlightNumber(),
                request.getOrigin(),
                request.getDestination(),
                request.getDepartureTime(),
                request.getArrivalTime(),
                request.getTotalSeats());

        return scheduledFlightRepository.save(flight);
    }

    public List<ScheduledFlight> searchScheduledFlights(
            String origin,
            String destination,
            LocalDate date) {

        LocalDateTime start = date.atStartOfDay();
        LocalDateTime end = date.atTime(LocalTime.MAX);

        return scheduledFlightRepository
                .findByOriginAndDestinationAndDepartureTimeBetween(
                        origin,
                        destination,
                        start,
                        end);
    }

}