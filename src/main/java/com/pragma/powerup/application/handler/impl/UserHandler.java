package com.pragma.powerup.application.handler.impl;

import com.pragma.powerup.application.dto.request.CreateOwnerRequestDto;
import com.pragma.powerup.application.dto.response.OwnerCreatedResponseDto;
import com.pragma.powerup.application.handler.IUserHandler;
import com.pragma.powerup.application.mapper.IUserRequestMapper;
import com.pragma.powerup.application.mapper.IUserResponseMapper;
import com.pragma.powerup.domain.api.IUserServicePort;
import com.pragma.powerup.domain.model.UserModel;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserHandler implements IUserHandler {

    private final IUserRequestMapper userRequestMapper;
    private final IUserResponseMapper userResponseMapper;
    private final IUserServicePort userServicePort;

    @Override
    public OwnerCreatedResponseDto createOwner(CreateOwnerRequestDto createOwnerRequestDto) {
        UserModel userModel = userRequestMapper.toUserModel(createOwnerRequestDto);
        userModel = userServicePort.saveOwner(userModel);
        return userResponseMapper.toOwnerCreatedResponseDto(userModel);
    }

    @Override
    public boolean isOwner(Long userId) {
        return userServicePort.isOwner(userId);
    }

}