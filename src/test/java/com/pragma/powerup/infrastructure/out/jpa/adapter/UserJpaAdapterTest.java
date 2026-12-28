package com.pragma.powerup.infrastructure.out.jpa.adapter;

import com.pragma.powerup.domain.constants.RoleConstants;
import com.pragma.powerup.domain.model.UserModel;
import com.pragma.powerup.infrastructure.out.jpa.entity.RoleEntity;
import com.pragma.powerup.infrastructure.out.jpa.entity.UserEntity;
import com.pragma.powerup.infrastructure.out.jpa.mapper.IUserEntityMapper;
import com.pragma.powerup.infrastructure.out.jpa.repository.IUserRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UserJpaAdapterTest {

    @Mock
    private IUserRepository userRepository;

    @Mock
    private IUserEntityMapper userEntityMapper;

    @InjectMocks
    private UserJpaAdapter userJpaAdapter;

    @Test
    @DisplayName("Should map user, persist entity, and return model mapped from saved entity")
    void saveUser_ShouldReturnSavedUserModel_WhenUserIsPersisted() {
        UserModel inputModel = buildUserModel(null);
        UserEntity mappedEntity = buildUserEntity(null);
        UserEntity savedEntity = buildUserEntity(1L);
        UserModel expectedModel = buildUserModel(1L);

        when(userEntityMapper.toEntity(inputModel)).thenReturn(mappedEntity);
        when(userRepository.save(mappedEntity)).thenReturn(savedEntity);
        when(userEntityMapper.toModel(savedEntity)).thenReturn(expectedModel);

        UserModel result = userJpaAdapter.saveUser(inputModel);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals(expectedModel.getEmail(), result.getEmail());
        assertEquals(expectedModel.getDni(), result.getDni());
        assertEquals(expectedModel.getRoleId(), result.getRoleId());
        verify(userEntityMapper).toEntity(inputModel);
        verify(userRepository).save(mappedEntity);
        verify(userEntityMapper).toModel(savedEntity);
    }

    @Test
    @DisplayName("Should return true when DNI exists in repository")
    void existsDni_ShouldReturnTrue_WhenDniExists() {
        when(userRepository.existsByDni("1098765432")).thenReturn(true);

        boolean result = userJpaAdapter.existsDni("1098765432");

        assertTrue(result);
        verify(userRepository).existsByDni("1098765432");
    }

    @Test
    @DisplayName("Should return false when DNI does not exist in repository")
    void existsDni_ShouldReturnFalse_WhenDniDoesNotExist() {
        when(userRepository.existsByDni("1098765432")).thenReturn(false);

        boolean result = userJpaAdapter.existsDni("1098765432");

        assertFalse(result);
        verify(userRepository).existsByDni("1098765432");
    }

    @Test
    @DisplayName("Should return true when email exists in repository ignoring case")
    void existsEmail_ShouldReturnTrue_WhenEmailExists() {
        when(userRepository.existsByEmailIgnoreCase("juan.perez@example.com")).thenReturn(true);

        boolean result = userJpaAdapter.existsEmail("juan.perez@example.com");

        assertTrue(result);
        verify(userRepository).existsByEmailIgnoreCase("juan.perez@example.com");
    }

    @Test
    @DisplayName("Should return false when email does not exist in repository")
    void existsEmail_ShouldReturnFalse_WhenEmailDoesNotExist() {
        when(userRepository.existsByEmailIgnoreCase("juan.perez@example.com")).thenReturn(false);

        boolean result = userJpaAdapter.existsEmail("juan.perez@example.com");

        assertFalse(result);
        verify(userRepository).existsByEmailIgnoreCase("juan.perez@example.com");
    }

    @Test
    @DisplayName("Should return true when user exists by id in repository")
    void existsById_ShouldReturnTrue_WhenUserExists() {
        when(userRepository.existsById(1L)).thenReturn(true);

        boolean result = userJpaAdapter.existsById(1L);

        assertTrue(result);
        verify(userRepository).existsById(1L);
    }

    @Test
    @DisplayName("Should return false when user does not exist by id in repository")
    void existsById_ShouldReturnFalse_WhenUserDoesNotExist() {
        when(userRepository.existsById(1L)).thenReturn(false);

        boolean result = userJpaAdapter.existsById(1L);

        assertFalse(result);
        verify(userRepository).existsById(1L);
    }

    @Test
    @DisplayName("Should return true when user exists with given role name ignoring case")
    void existsByIdAndRoleName_ShouldReturnTrue_WhenUserHasRole() {
        when(userRepository.existsByIdAndRoleNameIgnoreCase(1L, RoleConstants.ROLE_OWNER)).thenReturn(true);

        boolean result = userJpaAdapter.existsByIdAndRoleName(1L, RoleConstants.ROLE_OWNER);

        assertTrue(result);
        verify(userRepository).existsByIdAndRoleNameIgnoreCase(1L, RoleConstants.ROLE_OWNER);
    }

    @Test
    @DisplayName("Should return false when user does not have given role name")
    void existsByIdAndRoleName_ShouldReturnFalse_WhenUserDoesNotHaveRole() {
        when(userRepository.existsByIdAndRoleNameIgnoreCase(1L, RoleConstants.ROLE_OWNER)).thenReturn(false);

        boolean result = userJpaAdapter.existsByIdAndRoleName(1L, RoleConstants.ROLE_OWNER);

        assertFalse(result);
        verify(userRepository).existsByIdAndRoleNameIgnoreCase(1L, RoleConstants.ROLE_OWNER);
    }

    private UserModel buildUserModel(Long id) {
        UserModel user = new UserModel();
        user.setId(id);
        user.setName("Juan");
        user.setLastname("Perez");
        user.setDni("1098765432");
        user.setPhone("+573005698325");
        user.setBirthDate(LocalDate.of(1995, 5, 20));
        user.setEmail("juan.perez@example.com");
        user.setPassword("encodedPassword");
        user.setRoleId(2L);
        return user;
    }

    private UserEntity buildUserEntity(Long id) {
        RoleEntity role = new RoleEntity();
        role.setId(2L);

        UserEntity entity = new UserEntity();
        entity.setId(id);
        entity.setName("Juan");
        entity.setLastname("Perez");
        entity.setDni("1098765432");
        entity.setPhone("+573005698325");
        entity.setBirthDate(LocalDate.of(1995, 5, 20));
        entity.setEmail("juan.perez@example.com");
        entity.setPassword("encodedPassword");
        entity.setRole(role);
        return entity;
    }

}
