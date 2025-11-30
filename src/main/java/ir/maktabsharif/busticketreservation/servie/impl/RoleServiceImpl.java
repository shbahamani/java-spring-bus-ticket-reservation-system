package ir.maktabsharif.busticketreservation.servie.impl;

import ir.maktabsharif.busticketreservation.domain.user.Role;
import ir.maktabsharif.busticketreservation.repository.RoleRepository;
import ir.maktabsharif.busticketreservation.servie.RoleService;
import ir.maktabsharif.busticketreservation.servie.base.BaseServiceImpl;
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
}
