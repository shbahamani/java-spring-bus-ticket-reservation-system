package ir.maktabsharif.busticketreservation.service;

import ir.maktabsharif.busticketreservation.domain.user.Role;
import ir.maktabsharif.busticketreservation.repository.RoleRepository;
import ir.maktabsharif.busticketreservation.service.base.BaseService;

public interface RoleService extends BaseService<Role, Long, RoleRepository> {

    Role getRoleByRoleName(String roleName);

    boolean roleNameExists(String roleName);
}
