package ir.maktabsharif.busticketreservation.service;

import ir.maktabsharif.busticketreservation.domain.user.UserEntity;
import ir.maktabsharif.busticketreservation.dto.UserDto;
import ir.maktabsharif.busticketreservation.repository.UserRepository;
import ir.maktabsharif.busticketreservation.service.base.BaseService;

public interface UserService extends BaseService<UserEntity, Long, UserRepository> {
    UserEntity getUserByUsername(String username);

    boolean usernameExists(String username);

    boolean emailExists(String email);

    void registerUser(UserDto dto);

    void loginUser(UserDto dto);
}
