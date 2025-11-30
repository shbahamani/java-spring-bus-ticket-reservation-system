package ir.maktabsharif.busticketreservation.repository;

import ir.maktabsharif.busticketreservation.domain.company.BusTrip;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface BusTripRepository extends JpaRepository<BusTrip, Long> {
    List<BusTrip> findByOriginAndDestinationAndDepartureDateOrderByDepartureTimeAsc
            (String origin,
             String destination,
             LocalDate departureDate);
}
