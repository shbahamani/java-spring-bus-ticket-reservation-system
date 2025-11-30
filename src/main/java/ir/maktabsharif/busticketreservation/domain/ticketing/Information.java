package ir.maktabsharif.busticketreservation.domain.ticketing;

import ir.maktabsharif.busticketreservation.enums.Gender;
import jakarta.persistence.*;

@Embeddable
public class Information {

    @Column(nullable = false)
    private String passengerName;

    @Column(nullable = false)
    private Gender gender;
}
