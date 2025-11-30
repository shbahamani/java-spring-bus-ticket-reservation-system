package ir.maktabsharif.busticketreservation.servie;

import ir.maktabsharif.busticketreservation.domain.user.UserEntity;
import ir.maktabsharif.busticketreservation.repository.UserRepository;
import ir.maktabsharif.busticketreservation.servie.base.BaseService;

public interface UserService extends BaseService<UserEntity, Long, UserRepository> {
    UserEntity getUserByUsername(String username);
    boolean usernameExists(String username);
}
