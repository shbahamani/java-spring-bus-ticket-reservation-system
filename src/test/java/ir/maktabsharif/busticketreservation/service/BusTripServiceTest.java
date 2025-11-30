package ir.maktabsharif.busticketreservation.service;

import ir.maktabsharif.busticketreservation.domain.company.BusTrip;
import ir.maktabsharif.busticketreservation.domain.company.Company;
import ir.maktabsharif.busticketreservation.servie.BusTripService;
import ir.maktabsharif.busticketreservation.servie.CompanyService;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
public class BusTripServiceTest {

    private BusTripService busTripService;
    private CompanyService companyService;

    @Autowired
    public BusTripServiceTest(BusTripService busTripService, CompanyService companyService) {
        this.busTripService = busTripService;
        this.companyService = companyService;
    }

    @Test
    void contextLoads() {
    }

    @BeforeEach
    public void setUp() {

    }

    @Test
    void save_validEntity_returnsSavedEntity(){
        Company company = Company.builder().companyName("Iran Payam").build();
        companyService.save(company);
        BusTrip busTrip = BusTrip.builder().origin("Tehran").destination("Ahvaz").company(company).build();

        BusTrip saved = busTripService.save(busTrip);
        assertNotNull(saved);
    }

    @Test
    void save_invalidEntity_returnsNull(){

    }

    @Test
    void findAll_returnsAllEntities(){
        List<Company> companies = new ArrayList<>();
        Company company0 = Company.builder().companyName("Iran Payam").build();
        Company company1 = Company.builder().companyName("Seir o Safar").build();
        Company company2 = Company.builder().companyName("Royal Safar Iranian").build();
        Company company3 = Company.builder().companyName("Hamsafar").build();
        companies.add(company0);
        companies.add(company1);
        companies.add(company2);
        companies.add(company3);

        List<BusTrip> busTrips = new ArrayList<>();

        BusTrip trip1 = BusTrip.builder()
                .origin("Tehran")
                .destination("Ahvaz")
                .departureDate(LocalDate.of(2025, 1, 12))
                .departureTime(LocalTime.of(8, 30))
                .company(company1)
                .build();

        BusTrip trip2 = BusTrip.builder()
                .origin("Shiraz")
                .destination("Tehran")
                .departureDate(LocalDate.of(2025, 1, 15))
                .departureTime(LocalTime.of(19, 0))
                .company(company2)
                .build();

        BusTrip trip3 = BusTrip.builder()
                .origin("Isfahan")
                .destination("Mashhad")
                .departureDate(LocalDate.of(2025, 1, 20))
                .departureTime(LocalTime.of(14, 15))
                .company(company0)
                .build();

        BusTrip trip4 = BusTrip.builder()
                .origin("Tabriz")
                .destination("Tehran")
                .departureDate(LocalDate.of(2025, 1, 18))
                .departureTime(LocalTime.of(22, 45))
                .company(company3)
                .build();

        busTrips.add(trip1);
        busTrips.add(trip2);
        busTrips.add(trip3);
        busTrips.add(trip4);

        List<BusTrip> allTrips = busTripService.findAll();

        assertEquals(4, allTrips.size());
    }



}
