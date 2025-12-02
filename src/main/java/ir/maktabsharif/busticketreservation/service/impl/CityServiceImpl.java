package ir.maktabsharif.busticketreservation.service.impl;

import ir.maktabsharif.busticketreservation.domain.company.City;
import ir.maktabsharif.busticketreservation.repository.CityRepository;
import ir.maktabsharif.busticketreservation.service.CityService;
import ir.maktabsharif.busticketreservation.service.base.BaseServiceImpl;
import org.springframework.stereotype.Service;

@Service
public class CityServiceImpl extends BaseServiceImpl<City, Long, CityRepository> implements CityService {
    public CityServiceImpl(CityRepository repository) {
        super(repository);
    }

    @Override
    public City update(City city) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public Long countCities() {
        return repository.count();
    }

    @Override
    public boolean cityExists(String cityName) {
        return repository.existsByCityName(cityName);
    }
}
