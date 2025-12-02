package ir.maktabsharif.busticketreservation.domain.company;

import ir.maktabsharif.busticketreservation.domain.base.BaseModel;
import ir.maktabsharif.busticketreservation.domain.ticketing.Ticket;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@EqualsAndHashCode(callSuper = true)
@Builder
@Table(name = "bus_trips")
public class BusTrip extends BaseModel<Long> {

    private String busTripId;

    private String departure;

    private String destination;

    private LocalDate departureDate;

    private LocalTime departureTime;

    @OneToMany(mappedBy = "busTrip")
    private Set<Ticket> tickets = new HashSet<>();

    @ManyToOne
    @JoinColumn(nullable = false)
    private Company company;
}
