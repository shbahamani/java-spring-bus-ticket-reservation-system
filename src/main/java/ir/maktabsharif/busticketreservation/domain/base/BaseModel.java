package ir.maktabsharif.busticketreservation.domain.base;

import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.time.LocalDate;

@MappedSuperclass
@Getter
@NoArgsConstructor
public class BaseModel<ID extends Serializable> implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequence_generator")
    @SequenceGenerator(name = "sequence_generator", sequenceName = "sequence_item", allocationSize = 1)
    protected ID id;

    private LocalDate createdAt;

    private LocalDate updatedAt;

    @PrePersist
    public void createdAt(){
        this.createdAt = LocalDate.now();
        this.updatedAt = createdAt;
    }

    @PreUpdate
    public void updatedAt(){
        this.updatedAt = LocalDate.now();
    }
}
