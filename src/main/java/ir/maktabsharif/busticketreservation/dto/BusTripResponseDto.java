package ir.maktabsharif.busticketreservation.dto;

public record BusTripResponseDto (
        Long id,
        String departure,
        String destination,
        String departureDate,
        String departureTime
) {
}
