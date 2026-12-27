package com.pragma.powerup.application.handler.impl;

import com.pragma.powerup.application.dto.request.CreateOwnerRequestDto;
import com.pragma.powerup.application.dto.response.OwnerCreatedResponseDto;
import com.pragma.powerup.application.mapper.IUserRequestMapper;
import com.pragma.powerup.application.mapper.IUserResponseMapper;
import com.pragma.powerup.domain.api.IUserServicePort;
import com.pragma.powerup.domain.constants.UserConstants;
import com.pragma.powerup.domain.exception.ResourceAlreadyExistsException;
import com.pragma.powerup.domain.model.UserModel;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UserHandlerTest {

    @Mock
    private IUserRequestMapper userRequestMapper;

    @Mock
    private IUserResponseMapper userResponseMapper;

    @Mock
    private IUserServicePort userServicePort;

    @InjectMocks
    private UserHandler userHandler;

    @Test
    @DisplayName("Should map request, save owner, and return response DTO when request is valid")
    void createOwner_ShouldReturnOwnerCreatedResponseDto_WhenRequestIsValid() {
        CreateOwnerRequestDto requestDto = buildRequestDto();
        UserModel mappedModel = buildUserModel(null, null);
        UserModel savedModel = buildUserModel(1L, 2L);
        OwnerCreatedResponseDto expectedResponse = buildResponseDto(1L);

        when(userRequestMapper.toUserModel(requestDto)).thenReturn(mappedModel);
        when(userServicePort.saveOwner(mappedModel)).thenReturn(savedModel);
        when(userResponseMapper.toOwnerCreatedResponseDto(savedModel)).thenReturn(expectedResponse);

        OwnerCreatedResponseDto result = userHandler.createOwner(requestDto);

        assertNotNull(result);
        assertEquals(expectedResponse.getId(), result.getId());
        assertEquals(expectedResponse.getName(), result.getName());
        assertEquals(expectedResponse.getLastname(), result.getLastname());
        assertEquals(expectedResponse.getDni(), result.getDni());
        assertEquals(expectedResponse.getPhone(), result.getPhone());
        assertEquals(expectedResponse.getBirthDate(), result.getBirthDate());
        assertEquals(expectedResponse.getEmail(), result.getEmail());

        verify(userRequestMapper).toUserModel(requestDto);
        verify(userServicePort).saveOwner(mappedModel);
        verify(userResponseMapper).toOwnerCreatedResponseDto(savedModel);
    }

    @Test
    @DisplayName("Should propagate exception and not map response when service fails")
    void createOwner_ShouldPropagateException_WhenServiceThrowsException() {
        CreateOwnerRequestDto requestDto = buildRequestDto();
        UserModel mappedModel = buildUserModel(null, null);
        String errorMessage = String.format(UserConstants.EMAIL_ALREADY_EXISTS_MESSAGE, requestDto.getEmail());

        when(userRequestMapper.toUserModel(requestDto)).thenReturn(mappedModel);
        when(userServicePort.saveOwner(mappedModel)).thenThrow(new ResourceAlreadyExistsException(errorMessage));

        ResourceAlreadyExistsException exception = assertThrows(
                ResourceAlreadyExistsException.class,
                () -> userHandler.createOwner(requestDto)
        );

        assertEquals(errorMessage, exception.getMessage());
        verify(userRequestMapper).toUserModel(requestDto);
        verify(userServicePort).saveOwner(mappedModel);
        verifyNoInteractions(userResponseMapper);
    }

    private CreateOwnerRequestDto buildRequestDto() {
        return new CreateOwnerRequestDto(
                "Juan",
                "Perez",
                "1098765432",
                "+573005698325",
                LocalDate.of(1995, 5, 20),
                "juan.perez@example.com",
                "Password123*"
        );
    }

    private UserModel buildUserModel(Long id, Long roleId) {
        UserModel user = new UserModel();
        user.setId(id);
        user.setName("Juan");
        user.setLastname("Perez");
        user.setDni("1098765432");
        user.setPhone("+573005698325");
        user.setBirthDate(LocalDate.of(1995, 5, 20));
        user.setEmail("juan.perez@example.com");
        user.setPassword("Password123*");
        user.setRoleId(roleId);
        return user;
    }

    private OwnerCreatedResponseDto buildResponseDto(Long id) {
        return new OwnerCreatedResponseDto(
                id,
                "Juan",
                "Perez",
                "1098765432",
                "+573005698325",
                LocalDate.of(1995, 5, 20),
                "juan.perez@example.com"
        );
    }

}
