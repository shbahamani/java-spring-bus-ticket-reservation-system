package ir.maktabsharif.busticketreservation.domain.ticketing;

import ir.maktabsharif.busticketreservation.domain.company.BusTrip;
import ir.maktabsharif.busticketreservation.domain.base.BaseModel;
import jakarta.persistence.*;
import lombok.*;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Builder
@Table(name = "tickets")
public class Ticket extends BaseModel<Long> {

    private String ticketId;

    @Column(unique = true)
    private String seatNumber;

    @Embedded
    private Information information;

    @ManyToOne
    private Purchase purchase;

    @ManyToOne
    private BusTrip busTrip;
}
