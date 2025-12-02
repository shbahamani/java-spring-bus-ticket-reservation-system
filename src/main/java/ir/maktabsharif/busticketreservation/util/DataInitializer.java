package ir.maktabsharif.busticketreservation.util;

import ir.maktabsharif.busticketreservation.domain.company.BusTrip;
import ir.maktabsharif.busticketreservation.domain.company.City;
import ir.maktabsharif.busticketreservation.domain.company.Company;
import ir.maktabsharif.busticketreservation.domain.user.Role;
import ir.maktabsharif.busticketreservation.domain.user.UserEntity;
import ir.maktabsharif.busticketreservation.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Set;

@Component
public class DataInitializer implements CommandLineRunner {

    private final RoleService roleService;
    private final UserService userService;
    private final PasswordEncoder passwordEncoder;
    private final CityService cityService;
    private final BusTripService busTripService;
    private final CompanyService companyService;

    @Autowired
    public DataInitializer(RoleService roleService,
                           UserService userService,
                           PasswordEncoder passwordEncoder,
                           CityService cityService,
                           BusTripService busTripService,
                           CompanyService companyService) {
        this.roleService = roleService;
        this.userService = userService;
        this.passwordEncoder = passwordEncoder;
        this.cityService = cityService;
        this.busTripService = busTripService;
        this.companyService = companyService;
    }

    @Override
    public void run(String... args) throws Exception {
        initializeRoles();
        initializeAdmin();
        initializeCompanies();
        initializeCities();
        initializeBusTrips();
    }

    private void initializeCompanies() {
        String[] companyNames = {
                "TBT",
                "IranPayma",
                "Sir o Safar",
                "Jahangard",
                "Royal Safar",
                "Homa Safar",
                "Sepehr",
                "Royal Tour",
                "SafarAvaran",
                "Aseman Safar"
        };

        for (String name : companyNames) {
            if (!companyService.companyExists(name)) {
                companyService.save(
                        Company.builder()
                                .companyName(name)
                                .build()
                );
            }
        }
    }


    private void initializeCities() {
        String[] cities = {"Tehran", "Mashhad", "Isfahan", "Shiraz", "Tabriz", "Karaj", "Ahvaz", "Qom", "Rasht", "Yazd"};
        for (String cityName : cities) {
            if (!cityService.cityExists(cityName)) {
                cityService.save(
                        City.builder()
                                .cityName(cityName)
                                .build()
                );
            }
        }
    }

    private void initializeAdmin() {
        if (!userService.usernameExists("admin")) {
            Role roleAdmin = roleService.getRoleByRoleName("ROLE_ADMIN");
            Role roleUser = roleService.getRoleByRoleName("ROLE_USER");
            userService.save(
                    UserEntity.builder()
                            .username("admin")
                            .password(passwordEncoder.encode("admin"))
                            .email("admin@example.com")
                            .roles(Set.of(roleAdmin, roleUser))
                            .build()
            );
        }
    }

    private void initializeRoles() {
        if (!roleService.roleNameExists("ROLE_USER")) {
            roleService.save(Role.builder()
                    .roleName("ROLE_USER")
                    .build());
        }

        if (!roleService.roleNameExists("ROLE_ADMIN")) {
            roleService.save(Role.builder()
                    .roleName("ROLE_ADMIN")
                    .build());
        }
    }

    private void initializeBusTrips() {
        var existingTrips = busTripService.findAll();
        if (!existingTrips.isEmpty()) return;

        var cities = cityService.findAll();
        var companies = companyService.findAll();
        if (cities.size() < 2 || companies.isEmpty()) return;

        LocalDate startDate = LocalDate.now().plusDays(1);
        int tripIdCounter = 1;

        for (int dayOffset = 0; dayOffset < 4; dayOffset++) {
            LocalDate date = startDate.plusDays(dayOffset);

            for (int depIndex = 0; depIndex < cities.size(); depIndex++) {
                for (int destIndex = 0; destIndex < cities.size(); destIndex++) {
                    if (depIndex == destIndex) continue;

                    City departureCity = cities.get(depIndex);
                    City destinationCity = cities.get(destIndex);


                    for (int i = 0; i < 5; i++) {
                        Company company = companies.get((i + depIndex) % companies.size());
                        LocalTime time = LocalTime.of(8 + i * 2, 0);

                        BusTrip busTrip = BusTrip.builder()
                                .busTripId("BT-" + tripIdCounter++)
                                .departure(departureCity.getCityName())
                                .destination(destinationCity.getCityName())
                                .departureDate(date)
                                .departureTime(time)
                                .company(company)
                                .build();

                        busTripService.save(busTrip);
                    }
                }
            }
        }
    }

}
