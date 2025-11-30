package ir.maktabsharif.busticketreservation.servie.base;

import ir.maktabsharif.busticketreservation.domain.base.BaseModel;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.JpaRepository;

import java.io.Serializable;
import java.util.List;

public abstract class BaseServiceImpl<
        T extends BaseModel<ID>,
        ID extends Serializable,
        R extends JpaRepository<T, ID>>
        implements BaseService<T, ID, R> {

    protected final R repository;
    protected final String ENTITY_NOT_FOUND = "Entity not found";

    public BaseServiceImpl(R repository) {
        this.repository = repository;
    }

    @Override
    public T save(T t) {
        prePersist(t);
        T saved = repository.save(t);
        postPersist(saved);
        return saved;
    }

    @Override
    public T findById(ID id) {
        return repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(ENTITY_NOT_FOUND));
    }

    @Override
    public List<T> findAll() {
        return repository.findAll();
    }

    @Override
    public void delete(ID id) {
        preDelete(id);
        repository.deleteById(id);
        postDelete(id);
    }

    public abstract T update(T t);

    protected void prePersist(T t) {}

    protected void postPersist(T t) {}

    protected void preDelete(ID id) {}

    protected void postDelete(ID id) {}

}
