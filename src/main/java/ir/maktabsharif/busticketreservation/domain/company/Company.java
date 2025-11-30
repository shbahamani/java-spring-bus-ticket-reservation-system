package ir.maktabsharif.busticketreservation.domain.company;

import ir.maktabsharif.busticketreservation.domain.base.BaseModel;
import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@EqualsAndHashCode(callSuper = true)
@Builder
@Table(name = "companies")
public class Company extends BaseModel<Long> {

    @Column(unique = true)
    private String companyName;

    @OneToMany(mappedBy = "company")
    private Set<BusTrip> busTrips = new HashSet<>();
}
