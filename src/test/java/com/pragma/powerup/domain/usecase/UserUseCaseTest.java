package com.pragma.powerup.domain.usecase;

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
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UserUseCaseTest {

    @Mock
    private IRolePersistencePort rolePersistencePort;

    @Mock
    private IUserPersistencePort userPersistencePort;

    @Mock
    private IPasswordEncoderPort passwordEncoderPort;

    @InjectMocks
    private UserUseCase userUseCase;

    @Test
    @DisplayName("Should save owner with normalized email, assigned role, and encoded password when data is valid")
    void saveOwner_ShouldSaveOwnerWithRoleAndEncodedPassword_WhenDataIsValid() {
        UserModel user = buildValidUser();
        user.setEmail("  Juan.Perez@Example.COM  ");
        RoleModel ownerRole = buildOwnerRole();
        UserModel persistedUser = buildValidUser();
        persistedUser.setId(1L);
        persistedUser.setRoleId(ownerRole.getId());
        persistedUser.setPassword("encodedPassword");
        ArgumentCaptor<UserModel> userCaptor = ArgumentCaptor.forClass(UserModel.class);

        when(userPersistencePort.existsDni(user.getDni())).thenReturn(false);
        when(userPersistencePort.existsEmail("juan.perez@example.com")).thenReturn(false);
        when(rolePersistencePort.findByName(RoleConstants.ROLE_OWNER)).thenReturn(ownerRole);
        when(passwordEncoderPort.encodePassword("Password123*")).thenReturn("encodedPassword");
        when(userPersistencePort.saveUser(any(UserModel.class))).thenReturn(persistedUser);

        UserModel result = userUseCase.saveOwner(user);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals(ownerRole.getId(), result.getRoleId());
        assertEquals("juan.perez@example.com", result.getEmail());
        assertEquals("encodedPassword", result.getPassword());

        verify(userPersistencePort).existsDni("1098765432");
        verify(userPersistencePort).existsEmail("juan.perez@example.com");
        verify(rolePersistencePort).findByName(RoleConstants.ROLE_OWNER);
        verify(passwordEncoderPort).encodePassword("Password123*");
        verify(userPersistencePort).saveUser(userCaptor.capture());

        UserModel savedArgument = userCaptor.getValue();
        assertEquals(ownerRole.getId(), savedArgument.getRoleId());
        assertEquals("juan.perez@example.com", savedArgument.getEmail());
        assertEquals("encodedPassword", savedArgument.getPassword());
        assertEquals("1098765432", savedArgument.getDni());
    }

    @Test
    @DisplayName("Should throw InvalidDataException without calling ports when user is null")
    void saveOwner_ShouldThrowInvalidDataException_WhenUserIsNull() {
        UserModel user = null;

        InvalidDataException exception = assertThrows(
                InvalidDataException.class,
                () -> userUseCase.saveOwner(user)
        );

        assertEquals(UserConstants.ErrorMessages.USER_DATA_REQUIRED, exception.getMessage());
        verifyNoInteractions(userPersistencePort, rolePersistencePort, passwordEncoderPort);
    }

    @Test
    @DisplayName("Should throw InvalidDataException without calling ports when user data is invalid")
    void saveOwner_ShouldThrowInvalidDataException_WhenUserDataIsInvalid() {
        UserModel user = buildValidUser();
        user.setBirthDate(LocalDate.now().minusYears(UserConstants.Rules.AGE_ADULT).plusDays(1));

        InvalidDataException exception = assertThrows(
                InvalidDataException.class,
                () -> userUseCase.saveOwner(user)
        );

        assertTrue(exception.getErrors().contains(UserConstants.ErrorMessages.USER_UNDERAGE));
        verifyNoInteractions(userPersistencePort, rolePersistencePort, passwordEncoderPort);
    }

    @Test
    @DisplayName("Should throw ResourceAlreadyExistsException when DNI already exists")
    void saveOwner_ShouldThrowResourceAlreadyExistsException_WhenDniAlreadyExists() {
        UserModel user = buildValidUser();
        when(userPersistencePort.existsDni(user.getDni())).thenReturn(true);

        ResourceAlreadyExistsException exception = assertThrows(
                ResourceAlreadyExistsException.class,
                () -> userUseCase.saveOwner(user)
        );

        assertEquals(DomainErrorCode.DNI_ALREADY_EXISTS, exception.getCode());
        assertEquals(
                String.format(UserConstants.ErrorMessages.DNI_ALREADY_EXISTS, user.getDni()),
                exception.getMessage()
        );
        verify(userPersistencePort).existsDni(user.getDni());
        verify(userPersistencePort, never()).existsEmail(any());
        verify(userPersistencePort, never()).saveUser(any());
        verifyNoInteractions(rolePersistencePort, passwordEncoderPort);
    }

    @Test
    @DisplayName("Should throw ResourceAlreadyExistsException when email already exists")
    void saveOwner_ShouldThrowResourceAlreadyExistsException_WhenEmailAlreadyExists() {
        UserModel user = buildValidUser();
        when(userPersistencePort.existsDni(user.getDni())).thenReturn(false);
        when(userPersistencePort.existsEmail(user.getEmail())).thenReturn(true);

        ResourceAlreadyExistsException exception = assertThrows(
                ResourceAlreadyExistsException.class,
                () -> userUseCase.saveOwner(user)
        );

        assertEquals(DomainErrorCode.EMAIL_ALREADY_EXISTS, exception.getCode());
        assertEquals(
                String.format(UserConstants.ErrorMessages.EMAIL_ALREADY_EXISTS, user.getEmail()),
                exception.getMessage()
        );
        verify(userPersistencePort).existsDni(user.getDni());
        verify(userPersistencePort).existsEmail(user.getEmail());
        verify(userPersistencePort, never()).saveUser(any());
        verifyNoInteractions(rolePersistencePort, passwordEncoderPort);
    }

    @Test
    @DisplayName("Should throw ResourceNotFoundException when owner role does not exist")
    void saveOwner_ShouldThrowResourceNotFoundException_WhenOwnerRoleDoesNotExist() {
        UserModel user = buildValidUser();
        when(userPersistencePort.existsDni(user.getDni())).thenReturn(false);
        when(userPersistencePort.existsEmail(user.getEmail())).thenReturn(false);
        when(rolePersistencePort.findByName(RoleConstants.ROLE_OWNER)).thenReturn(null);

        ResourceNotFoundException exception = assertThrows(
                ResourceNotFoundException.class,
                () -> userUseCase.saveOwner(user)
        );

        assertEquals(DomainErrorCode.ROLE_NOT_FOUND, exception.getCode());
        assertEquals(
                String.format(RoleConstants.ROLE_NOT_FOUND_MESSAGE, RoleConstants.ROLE_OWNER),
                exception.getMessage()
        );
        verify(userPersistencePort).existsDni(user.getDni());
        verify(userPersistencePort).existsEmail(user.getEmail());
        verify(rolePersistencePort).findByName(RoleConstants.ROLE_OWNER);
        verify(userPersistencePort, never()).saveUser(any());
        verifyNoInteractions(passwordEncoderPort);
    }

    @Test
    @DisplayName("Should return true when user exists and has owner role")
    void isOwner_ShouldReturnTrue_WhenUserExistsAndHasOwnerRole() {
        Long userId = 1L;
        when(userPersistencePort.existsById(userId)).thenReturn(true);
        when(userPersistencePort.existsByIdAndRoleName(userId, RoleConstants.ROLE_OWNER)).thenReturn(true);

        boolean result = userUseCase.isOwner(userId);

        assertTrue(result);
        verify(userPersistencePort).existsById(userId);
        verify(userPersistencePort).existsByIdAndRoleName(userId, RoleConstants.ROLE_OWNER);
    }

    @Test
    @DisplayName("Should return false when user exists and does not have owner role")
    void isOwner_ShouldReturnFalse_WhenUserExistsAndDoesNotHaveOwnerRole() {
        Long userId = 1L;
        when(userPersistencePort.existsById(userId)).thenReturn(true);
        when(userPersistencePort.existsByIdAndRoleName(userId, RoleConstants.ROLE_OWNER)).thenReturn(false);

        boolean result = userUseCase.isOwner(userId);

        assertFalse(result);
        verify(userPersistencePort).existsById(userId);
        verify(userPersistencePort).existsByIdAndRoleName(userId, RoleConstants.ROLE_OWNER);
    }

    @Test
    @DisplayName("Should throw InvalidDataException without calling ports when user id is null")
    void isOwner_ShouldThrowInvalidDataException_WhenUserIdIsNull() {
        InvalidDataException exception = assertThrows(
                InvalidDataException.class,
                () -> userUseCase.isOwner(null)
        );

        assertEquals(UserConstants.ErrorMessages.USER_ID_INVALID, exception.getMessage());
        verifyNoInteractions(userPersistencePort, rolePersistencePort, passwordEncoderPort);
    }

    @Test
    @DisplayName("Should throw InvalidDataException without calling ports when user id is zero")
    void isOwner_ShouldThrowInvalidDataException_WhenUserIdIsZero() {
        InvalidDataException exception = assertThrows(
                InvalidDataException.class,
                () -> userUseCase.isOwner(0L)
        );

        assertEquals(UserConstants.ErrorMessages.USER_ID_INVALID, exception.getMessage());
        verifyNoInteractions(userPersistencePort, rolePersistencePort, passwordEncoderPort);
    }

    @Test
    @DisplayName("Should throw InvalidDataException without calling ports when user id is negative")
    void isOwner_ShouldThrowInvalidDataException_WhenUserIdIsNegative() {
        InvalidDataException exception = assertThrows(
                InvalidDataException.class,
                () -> userUseCase.isOwner(-1L)
        );

        assertEquals(UserConstants.ErrorMessages.USER_ID_INVALID, exception.getMessage());
        verifyNoInteractions(userPersistencePort, rolePersistencePort, passwordEncoderPort);
    }

    @Test
    @DisplayName("Should throw ResourceNotFoundException when user does not exist")
    void isOwner_ShouldThrowResourceNotFoundException_WhenUserDoesNotExist() {
        Long userId = 99L;
        when(userPersistencePort.existsById(userId)).thenReturn(false);

        ResourceNotFoundException exception = assertThrows(
                ResourceNotFoundException.class,
                () -> userUseCase.isOwner(userId)
        );

        assertEquals(DomainErrorCode.USER_NOT_FOUND, exception.getCode());
        assertEquals(
                String.format(UserConstants.ErrorMessages.USER_NOT_FOUND, userId),
                exception.getMessage()
        );
        verify(userPersistencePort).existsById(userId);
        verify(userPersistencePort, never()).existsByIdAndRoleName(any(), any());
    }

    private UserModel buildValidUser() {
        UserModel user = new UserModel();
        user.setName("Juan");
        user.setLastname("Perez");
        user.setDni("1098765432");
        user.setPhone("+573005698325");
        user.setBirthDate(LocalDate.now().minusYears(30));
        user.setEmail("juan.perez@example.com");
        user.setPassword("Password123*");
        return user;
    }

    private RoleModel buildOwnerRole() {
        RoleModel role = new RoleModel();
        role.setId(2L);
        role.setName(RoleConstants.ROLE_OWNER);
        role.setDescription("Restaurant owner");
        return role;
    }

}
