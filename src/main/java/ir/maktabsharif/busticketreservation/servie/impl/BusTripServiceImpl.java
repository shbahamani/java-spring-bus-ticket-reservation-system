package ir.maktabsharif.busticketreservation.servie.impl;

import ir.maktabsharif.busticketreservation.domain.company.BusTrip;
import ir.maktabsharif.busticketreservation.repository.BusTripRepository;
import ir.maktabsharif.busticketreservation.servie.BusTripService;
import ir.maktabsharif.busticketreservation.servie.base.BaseServiceImpl;

import java.time.LocalDate;
import java.util.List;

public class BusTripServiceImpl extends BaseServiceImpl<BusTrip, Long, BusTripRepository> implements BusTripService {

    public BusTripServiceImpl(BusTripRepository repository) {
        super(repository);
    }

    @Override
    public BusTrip update(BusTrip busTrip) {
        return null;
    }

    @Override
    public List<BusTrip> getSortedTrips(String origin, String destination, LocalDate departureDate) {
        return repository
                .findByOriginAndDestinationAndDepartureDateOrderByDepartureTimeAsc
                        (origin, destination, departureDate);
    }
}
