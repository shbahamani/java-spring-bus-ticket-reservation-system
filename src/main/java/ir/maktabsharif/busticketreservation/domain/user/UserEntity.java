package ir.maktabsharif.busticketreservation.domain.user;

import ir.maktabsharif.busticketreservation.domain.base.BaseModel;
import ir.maktabsharif.busticketreservation.domain.ticketing.Purchase;
import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@EqualsAndHashCode(callSuper = false)
@Builder
@Table(name = "users")
public class UserEntity extends BaseModel<Long> {

    @Column(unique = true, nullable = false)
    private String username;

    @Column(nullable = false)
    private String password;

    @Column(unique = true, nullable = false)
    private String email;

    @ManyToMany(fetch = FetchType.EAGER)
    private Set<Role> roles = new HashSet<>();

    @OneToMany(mappedBy = "user")
    private Set<Purchase> purchases = new HashSet<>();
}
