package com.bazaarflow.user_service.dto.response;


import com.bazaarflow.user_service.enums.Role;
import com.bazaarflow.user_service.enums.UserStatus;

import java.time.LocalDateTime;

public record UserResponse(

        Long id,

        String firstName,

        String lastName,

        String email,

        String phoneNumber,

        Role role,

        UserStatus status,

        Boolean emailVerified,

        LocalDateTime createdAt,

        LocalDateTime updatedAt

) {}
