package com.pragma.powerup.infrastructure.input.rest;

import com.pragma.powerup.application.dto.request.CreateOwnerRequestDto;
import com.pragma.powerup.application.dto.response.OwnerCreatedResponseDto;
import com.pragma.powerup.application.handler.IUserHandler;
import com.pragma.powerup.infrastructure.documentation.annotations.CreateOwnerDoc;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/user")
@RequiredArgsConstructor
public class UserRestController {

    private final IUserHandler userHandler;

    @CreateOwnerDoc
    @PostMapping("/owner")
    public ResponseEntity<OwnerCreatedResponseDto> createOwner(
            @Valid @RequestBody CreateOwnerRequestDto createOwnerRequestDto
    ) {
        return new ResponseEntity<>(userHandler.createOwner(createOwnerRequestDto), HttpStatus.CREATED);
    }

}
