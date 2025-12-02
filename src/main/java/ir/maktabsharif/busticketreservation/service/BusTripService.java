package ir.maktabsharif.busticketreservation.service;

import ir.maktabsharif.busticketreservation.domain.company.BusTrip;
import ir.maktabsharif.busticketreservation.dto.SearchBusTripDto;
import ir.maktabsharif.busticketreservation.repository.BusTripRepository;
import ir.maktabsharif.busticketreservation.service.base.BaseService;

import java.time.LocalDate;
import java.util.List;

public interface BusTripService extends BaseService<BusTrip, Long, BusTripRepository> {
    List<BusTrip> getSortedTrips(SearchBusTripDto search);
}
