package ir.maktabsharif.busticketreservation.service.impl;

import ir.maktabsharif.busticketreservation.domain.user.Role;
import ir.maktabsharif.busticketreservation.repository.RoleRepository;
import ir.maktabsharif.busticketreservation.service.RoleService;
import ir.maktabsharif.busticketreservation.service.base.BaseServiceImpl;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class RoleServiceImpl extends BaseServiceImpl<Role, Long, RoleRepository> implements RoleService {

    public RoleServiceImpl(RoleRepository repository) {
        super(repository);
    }

    @Override
    public Role update(Role role) {
        return null;
    }

    @Override
    public Role getRoleByRoleName(String roleName) {
        return repository.findByRoleName(roleName)
                .orElseThrow(() -> new EntityNotFoundException("Role not found"));
    }

    @Override
    public boolean roleNameExists(String roleName) {
        return repository.existsByRoleName(roleName);
    }
}
