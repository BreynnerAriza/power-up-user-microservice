package com.pragma.powerup.application.handler;

import com.pragma.powerup.application.dto.request.CreateOwnerRequestDto;
import com.pragma.powerup.application.dto.response.OwnerCreatedResponseDto;

public interface IUserHandler {

    OwnerCreatedResponseDto createOwner(CreateOwnerRequestDto createOwnerRequestDto);

    boolean isOwner(Long userId);

}
