package ir.maktabsharif.busticketreservation.util;

import ir.maktabsharif.busticketreservation.domain.user.Role;
import ir.maktabsharif.busticketreservation.servie.RoleService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final RoleService roleService;

    @Autowired
    public DataInitializer(RoleService roleService) {
        this.roleService = roleService;
    }

    @Override
    public void run(String... args) throws Exception {
        initializeRoles();
    }

    public void initializeRoles(){
        if (!roleService.roleNameExists("ROLE_USER")) {
            roleService.save(Role.builder()
                    .roleName("ROLE_USER")
                    .build());
        }

        if (!roleService.roleNameExists("ROLE_ADMIN")) {
            roleService.save(Role.builder()
                    .roleName("ROLE_ADMIN")
                    .build());
        }
    }
}
