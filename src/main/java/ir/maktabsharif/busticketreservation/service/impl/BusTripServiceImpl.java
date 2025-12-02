package ir.maktabsharif.busticketreservation.service.impl;

import ir.maktabsharif.busticketreservation.domain.company.BusTrip;
import ir.maktabsharif.busticketreservation.dto.SearchBusTripDto;
import ir.maktabsharif.busticketreservation.repository.BusTripRepository;
import ir.maktabsharif.busticketreservation.service.BusTripService;
import ir.maktabsharif.busticketreservation.service.base.BaseServiceImpl;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class BusTripServiceImpl extends BaseServiceImpl<BusTrip, Long, BusTripRepository> implements BusTripService {

    public BusTripServiceImpl(BusTripRepository repository) {
        super(repository);
    }

    @Override
    public BusTrip update(BusTrip busTrip) {
        return null;
    }

    @Override
    public List<BusTrip> getSortedTrips(SearchBusTripDto search) {
        return repository
                .findByDepartureAndDestinationAndDepartureDateOrderByDepartureTimeAsc
                        (search.departure(), search.destination(), search.departureDate());
    }
}
