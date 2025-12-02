package ir.maktabsharif.busticketreservation.domain.ticketing;

import ir.maktabsharif.busticketreservation.enums.Gender;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Embeddable
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class Information {

    @Column(nullable = false)
    private String passengerName;

    @Column(nullable = false)
    private Gender gender;
}
