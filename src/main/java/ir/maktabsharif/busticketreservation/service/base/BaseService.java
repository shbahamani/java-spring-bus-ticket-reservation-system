package ir.maktabsharif.busticketreservation.service.base;

import ir.maktabsharif.busticketreservation.domain.base.BaseModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.io.Serializable;
import java.util.List;


public interface BaseService<T extends BaseModel<ID>, ID extends Serializable, R extends JpaRepository<T, ID>> {
    T save(T t);

    T findById(ID id);

    List<T> findAll();

    T update(T t);

    void delete(ID id);
}
