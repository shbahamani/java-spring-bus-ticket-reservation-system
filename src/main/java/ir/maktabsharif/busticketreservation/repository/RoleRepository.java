package ir.maktabsharif.busticketreservation.repository;

import ir.maktabsharif.busticketreservation.domain.user.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role,Long> {

    Optional<Role> findByRoleName(String roleName);

    boolean existsByRoleName(String roleName);

}
