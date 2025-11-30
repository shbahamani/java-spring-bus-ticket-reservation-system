package ir.maktabsharif.busticketreservation.domain.user;

import ir.maktabsharif.busticketreservation.domain.base.BaseModel;
import ir.maktabsharif.busticketreservation.enums.RoleLevel;
import jakarta.persistence.*;
import lombok.*;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Builder
@Table(name = "roles")
public class Role extends BaseModel<Long> {

    private RoleLevel roleLevel;

    @Column(unique = true)
    private String roleName;
}
