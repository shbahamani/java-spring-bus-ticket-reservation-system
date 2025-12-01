package ir.maktabsharif.busticketreservation.domain.company;

import ir.maktabsharif.busticketreservation.domain.base.BaseModel;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.*;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@EqualsAndHashCode(callSuper = true)
@Builder
@Table(name = "cities")
public class City extends BaseModel<Long> {

    private String cityName;
}
