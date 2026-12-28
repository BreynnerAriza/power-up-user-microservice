package com.pragma.powerup.domain.spi;

import com.pragma.powerup.domain.model.UserModel;

public interface IUserPersistencePort {

    UserModel saveUser(UserModel userModel);

    boolean existsDni(String dni);

    boolean existsEmail(String email);

    boolean existsById(Long id);

    boolean existsByIdAndRoleName(Long id, String roleName);

}