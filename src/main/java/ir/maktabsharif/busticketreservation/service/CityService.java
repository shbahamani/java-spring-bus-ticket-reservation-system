package ir.maktabsharif.busticketreservation.service;

import ir.maktabsharif.busticketreservation.domain.company.City;
import ir.maktabsharif.busticketreservation.repository.CityRepository;
import ir.maktabsharif.busticketreservation.service.base.BaseService;

public interface CityService extends BaseService<City, Long, CityRepository> {
    Long countCities();
    boolean cityExists(String cityName);
}
