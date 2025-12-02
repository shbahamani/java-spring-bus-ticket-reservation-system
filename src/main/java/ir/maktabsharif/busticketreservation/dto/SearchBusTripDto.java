package ir.maktabsharif.busticketreservation.dto;

import java.time.LocalDate;

public record SearchBusTripDto (
        String departure, String destination, LocalDate departureDate
) {}
