package ir.maktabsharif.busticketreservation;

import ir.maktabsharif.busticketreservation.domain.company.City;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BusTicketReservationApplication {

    public static void main(String[] args) {
        SpringApplication.run(BusTicketReservationApplication.class, args);

        City route = new City();
    }

}
