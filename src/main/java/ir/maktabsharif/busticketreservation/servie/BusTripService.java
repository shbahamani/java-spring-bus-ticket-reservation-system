package ir.maktabsharif.busticketreservation.servie;

import ir.maktabsharif.busticketreservation.domain.company.BusTrip;
import ir.maktabsharif.busticketreservation.repository.BusTripRepository;
import ir.maktabsharif.busticketreservation.servie.base.BaseService;

import java.time.LocalDate;
import java.util.List;

public interface BusTripService extends BaseService<BusTrip, Long, BusTripRepository> {
    List<BusTrip> getSortedTrips(String origin, String destination, LocalDate departureDate);
}
