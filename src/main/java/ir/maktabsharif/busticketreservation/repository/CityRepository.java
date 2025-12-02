package ir.maktabsharif.busticketreservation.repository;

import ir.maktabsharif.busticketreservation.domain.company.City;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CityRepository extends JpaRepository<City, Long> {

    boolean existsByCityName(String cityName);
}
