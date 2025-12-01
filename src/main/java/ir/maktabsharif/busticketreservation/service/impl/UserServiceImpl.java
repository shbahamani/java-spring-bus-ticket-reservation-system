package ir.maktabsharif.busticketreservation.service.impl;

import ir.maktabsharif.busticketreservation.domain.user.UserEntity;
import ir.maktabsharif.busticketreservation.dto.UserDto;
import ir.maktabsharif.busticketreservation.exception.UserRegisterException;
import ir.maktabsharif.busticketreservation.mapper.UserMapper;
import ir.maktabsharif.busticketreservation.repository.UserRepository;
import ir.maktabsharif.busticketreservation.service.RoleService;
import ir.maktabsharif.busticketreservation.service.UserService;
import ir.maktabsharif.busticketreservation.service.base.BaseServiceImpl;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl extends BaseServiceImpl<UserEntity, Long, UserRepository> implements UserService {

    private PasswordEncoder encoder;
    private RoleService roleService;

    @Autowired
    public UserServiceImpl(UserRepository repository, PasswordEncoder encoder, RoleService roleService) {
        super(repository);
        this.encoder = encoder;
        this.roleService = roleService;
    }

    @Override
    public UserEntity update(UserEntity user) {
        return null;
    }

    @Override
    public UserEntity getUserByUsername(String username) {
        return repository.findByUsername(username)
                .orElseThrow(() -> new EntityNotFoundException("Username not found"));
    }

    @Override
    public boolean usernameExists(String username) {
        return repository.existsByUsername(username);
    }

    @Override
    public boolean emailExists(String email) {
        return repository.existsByEmail(email);
    }

    @Override
    public void registerUser(UserDto dto) {
        if (dto.username() == null || dto.password() == null || dto.email() == null ||
                dto.username().trim().isEmpty() || dto.password().trim().isEmpty() || dto.email().trim().isEmpty()) {
            throw new UserRegisterException("Please fill all the fields");
        }
        if (usernameExists(dto.username())) {
            throw new UserRegisterException("The username is already in use.");
        }
        if (emailExists(dto.email())) {
            throw new UserRegisterException("This email address is already registered on the site.");
        }
        try {
           save(UserMapper.toEntity(dto, encoder, roleService));
        } catch (Exception ex) {
            throw new UserRegisterException("There was an error registering the user.");
        }
    }

    @Override
    public void loginUser(UserDto dto) {

    }
}
