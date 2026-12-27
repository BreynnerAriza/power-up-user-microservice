package com.pragma.powerup.infrastructure.out.jpa.adapter;

import com.pragma.powerup.domain.constants.RoleConstants;
import com.pragma.powerup.domain.model.RoleModel;
import com.pragma.powerup.infrastructure.out.jpa.entity.RoleEntity;
import com.pragma.powerup.infrastructure.out.jpa.mapper.IRoleEntityMapper;
import com.pragma.powerup.infrastructure.out.jpa.repository.IRoleRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class RoleJpaAdapterTest {

    @Mock
    private IRoleRepository roleRepository;

    @Mock
    private IRoleEntityMapper roleEntityMapper;

    @InjectMocks
    private RoleJpaAdapter roleJpaAdapter;

    @Test
    @DisplayName("Should return mapped RoleModel when role exists by name")
    void findByName_ShouldReturnRoleModel_WhenRoleExists() {
        RoleEntity roleEntity = new RoleEntity();
        roleEntity.setId(2L);
        roleEntity.setName(RoleConstants.ROLE_OWNER);
        roleEntity.setDescription("Restaurant owner");

        RoleModel expectedRole = new RoleModel();
        expectedRole.setId(2L);
        expectedRole.setName(RoleConstants.ROLE_OWNER);
        expectedRole.setDescription("Restaurant owner");

        when(roleRepository.findByNameIgnoreCase(RoleConstants.ROLE_OWNER)).thenReturn(Optional.of(roleEntity));
        when(roleEntityMapper.toRoleModel(roleEntity)).thenReturn(expectedRole);

        RoleModel result = roleJpaAdapter.findByName(RoleConstants.ROLE_OWNER);

        assertNotNull(result);
        assertEquals(expectedRole.getId(), result.getId());
        assertEquals(expectedRole.getName(), result.getName());
        assertEquals(expectedRole.getDescription(), result.getDescription());
        verify(roleRepository).findByNameIgnoreCase(RoleConstants.ROLE_OWNER);
        verify(roleEntityMapper).toRoleModel(roleEntity);
    }

    @Test
    @DisplayName("Should return null without calling mapper when role does not exist")
    void findByName_ShouldReturnNull_WhenRoleDoesNotExist() {
        when(roleRepository.findByNameIgnoreCase("ROLE_UNKNOWN")).thenReturn(Optional.empty());

        RoleModel result = roleJpaAdapter.findByName("ROLE_UNKNOWN");

        assertNull(result);
        verify(roleRepository).findByNameIgnoreCase("ROLE_UNKNOWN");
        verifyNoInteractions(roleEntityMapper);
    }

}
