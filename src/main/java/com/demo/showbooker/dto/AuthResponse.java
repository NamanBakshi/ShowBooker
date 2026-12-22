package com.demo.showbooker.dto;

import com.demo.showbooker.enums.UserRole;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter @AllArgsConstructor
public class AuthResponse {
    private final String accessToken;
    private final Long userId;
    private final String email;
    private final UserRole role;
}
