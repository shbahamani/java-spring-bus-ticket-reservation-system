package ir.maktabsharif.busticketreservation.servie;

import ir.maktabsharif.busticketreservation.domain.user.Role;
import ir.maktabsharif.busticketreservation.repository.RoleRepository;
import ir.maktabsharif.busticketreservation.servie.base.BaseService;

public interface RoleService extends BaseService<Role, Long, RoleRepository> {

    Role getRoleByRoleName(String roleName);

    boolean roleNameExists(String roleName);
}
