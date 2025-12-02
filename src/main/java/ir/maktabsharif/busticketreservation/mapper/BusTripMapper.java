package ir.maktabsharif.busticketreservation.mapper;

import ir.maktabsharif.busticketreservation.domain.company.BusTrip;
import ir.maktabsharif.busticketreservation.dto.BusTripResponseDto;

import java.time.format.DateTimeFormatter;
import java.util.List;

public class BusTripMapper {

    public static List<BusTripResponseDto> toResponseDto(List<BusTrip> busTrips) {
        return busTrips.stream().map(BusTripMapper::toResponseDto).toList();
    }

    private static BusTripResponseDto toResponseDto(BusTrip busTrip) {
        return new BusTripResponseDto
                (
                        busTrip.getId(),
                        busTrip.getDeparture(),
                        busTrip.getDestination(),
                        busTrip.getDepartureDate().format(DateTimeFormatter.ISO_DATE),
                        busTrip.getDepartureTime().format(DateTimeFormatter.ISO_TIME)
                );
    }
}
