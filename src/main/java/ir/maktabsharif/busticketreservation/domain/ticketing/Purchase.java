package ir.maktabsharif.busticketreservation.domain.ticketing;

import ir.maktabsharif.busticketreservation.domain.user.UserEntity;
import ir.maktabsharif.busticketreservation.domain.base.BaseModel;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@EqualsAndHashCode(callSuper = true)
@Builder
@Table(name = "purcheses")
public class Purchase extends BaseModel<Long> {

    @ManyToOne
    private UserEntity user;

    @OneToMany(mappedBy = "purchase")
    private Set<Ticket> tickets = new HashSet<>();


}
