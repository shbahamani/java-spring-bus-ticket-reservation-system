package ir.maktabsharif.busticketreservation.mapper;

import ir.maktabsharif.busticketreservation.domain.user.UserEntity;
import ir.maktabsharif.busticketreservation.dto.UserDto;
import ir.maktabsharif.busticketreservation.service.RoleService;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.HashSet;
import java.util.Set;

public class UserMapper {

    private PasswordEncoder passwordEncoder;

    public static UserEntity toEntity(UserDto dto, PasswordEncoder encoder, RoleService roleService) {
        return UserEntity.builder()
                .username(dto.username())
                .password(encoder.encode(dto.password()))
                .email(dto.email())
                .roles(Set.of(roleService.getRoleByRoleName("ROLE_USER")))
                .purchases(new HashSet<>())
                .build();
    }
}
