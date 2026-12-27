package com.pragma.powerup.infrastructure.out.security.adapter;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class BcryptPasswordEncoderAdapterTest {

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private BcryptPasswordEncoderAdapter bcryptPasswordEncoderAdapter;

    @Test
    @DisplayName("Should delegate password encoding to PasswordEncoder and return encoded value")
    void encodePassword_ShouldReturnEncodedPassword_WhenRawPasswordIsProvided() {
        String rawPassword = "Password123*";
        String encodedPassword = "$2a$10$hashedPassword";
        when(passwordEncoder.encode(rawPassword)).thenReturn(encodedPassword);

        String result = bcryptPasswordEncoderAdapter.encodePassword(rawPassword);

        assertEquals(encodedPassword, result);
        verify(passwordEncoder).encode(rawPassword);
    }

}
