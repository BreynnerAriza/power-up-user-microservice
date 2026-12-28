package com.pragma.powerup.domain.usecase;

import com.pragma.powerup.domain.api.IUserServicePort;
import com.pragma.powerup.domain.constants.RoleConstants;
import com.pragma.powerup.domain.constants.UserConstants;
import com.pragma.powerup.domain.exception.DomainErrorCode;
import com.pragma.powerup.domain.exception.InvalidDataException;
import com.pragma.powerup.domain.exception.ResourceAlreadyExistsException;
import com.pragma.powerup.domain.exception.ResourceNotFoundException;
import com.pragma.powerup.domain.model.RoleModel;
import com.pragma.powerup.domain.model.UserModel;
import com.pragma.powerup.domain.spi.IPasswordEncoderPort;
import com.pragma.powerup.domain.spi.IRolePersistencePort;
import com.pragma.powerup.domain.spi.IUserPersistencePort;
import com.pragma.powerup.domain.validator.UserValidator;

public class UserUseCase implements IUserServicePort {

    private final IRolePersistencePort rolePersistencePort;
    private final IUserPersistencePort userPersistencePort;
    private final IPasswordEncoderPort passwordEncoderPort;

    public UserUseCase(
            IRolePersistencePort rolePersistencePort,
            IUserPersistencePort userPersistencePort,
            IPasswordEncoderPort passwordEncoderPort
    ) {
        this.rolePersistencePort = rolePersistencePort;
        this.userPersistencePort = userPersistencePort;
        this.passwordEncoderPort = passwordEncoderPort;
    }

    @Override
    public UserModel saveOwner(UserModel userModel) {
        return saveUser(userModel, RoleConstants.ROLE_OWNER);
    }

    @Override
    public boolean isOwner(Long userId) {
        return hasRole(userId, RoleConstants.ROLE_OWNER);
    }

    private boolean hasRole(Long userId, String roleName) {
        if (userId == null || userId <= 0) {
            throw new InvalidDataException(UserConstants.ErrorMessages.USER_ID_INVALID);
        }
        if (!userPersistencePort.existsById(userId)) {
            throw new ResourceNotFoundException(
                    DomainErrorCode.USER_NOT_FOUND,
                    String.format(UserConstants.ErrorMessages.USER_NOT_FOUND, userId)
            );
        }
        return userPersistencePort.existsByIdAndRoleName(userId, roleName);
    }

    private UserModel saveUser(UserModel userModel, String roleName) {
        UserValidator.validateNewUser(userModel);
        validateUserDoesNotExist(userModel);

        assignRole(userModel, roleName);
        userModel.setPassword(passwordEncoderPort.encodePassword(userModel.getPassword()));

        return userPersistencePort.saveUser(userModel);
    }

    private void validateUserDoesNotExist(UserModel userModel) {
        if (userPersistencePort.existsDni(userModel.getDni())) {
            throw new ResourceAlreadyExistsException(
                    DomainErrorCode.DNI_ALREADY_EXISTS,
                    String.format(UserConstants.ErrorMessages.DNI_ALREADY_EXISTS, userModel.getDni())
            );
        }
        if (userPersistencePort.existsEmail(userModel.getEmail())) {
            throw new ResourceAlreadyExistsException(
                    DomainErrorCode.EMAIL_ALREADY_EXISTS,
                    String.format(UserConstants.ErrorMessages.EMAIL_ALREADY_EXISTS, userModel.getEmail())
            );
        }
    }

    private void assignRole(UserModel userModel, String roleName) {
        RoleModel role = rolePersistencePort.findByName(roleName);
        if (role == null) {
            throw new ResourceNotFoundException(
                    DomainErrorCode.ROLE_NOT_FOUND,
                    String.format(RoleConstants.ROLE_NOT_FOUND_MESSAGE, roleName)
            );
        }
        userModel.setRoleId(role.getId());
    }

}