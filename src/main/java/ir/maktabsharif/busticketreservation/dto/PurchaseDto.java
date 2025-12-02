package ir.maktabsharif.busticketreservation.dto;

public record PurchaseDto(
        String passengerName,
        String gender,
        Long tripId
) {
}
