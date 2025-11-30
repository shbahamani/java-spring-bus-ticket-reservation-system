package ir.maktabsharif.busticketreservation.repository;

import ir.maktabsharif.busticketreservation.domain.user.Role;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleRepository extends JpaRepository<Role,Long> {
}
