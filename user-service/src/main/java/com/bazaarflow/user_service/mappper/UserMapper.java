package com.bazaarflow.user_service.mappper;


import com.bazaarflow.user_service.dto.request.UserRequest;
import com.bazaarflow.user_service.dto.response.UserResponse;
import com.bazaarflow.user_service.entity.UserEntity;
import com.bazaarflow.user_service.enums.Role;
import com.bazaarflow.user_service.enums.UserStatus;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public UserEntity toEntity(UserRequest request) {

        UserEntity userEntity = new UserEntity();

        userEntity.setFirstName(request.firstName());
        userEntity.setLastName(request.lastName());
        userEntity.setEmail(request.email());
        userEntity.setPhoneNumber(request.phoneNumber());

        //Default values controlled by backend
        userEntity.setRole(Role.CUSTOMER);
        userEntity.setStatus(UserStatus.ACTIVE);
        userEntity.setEmailVerified((false));

        return userEntity;
    }

    public UserResponse toResponse(UserEntity userEntity) {

        return new UserResponse(
                userEntity.getId(),
                userEntity.getFirstName(),
                userEntity.getLastName(),
                userEntity.getEmail(),
                userEntity.getPhoneNumber(),
                userEntity.getRole(),
                userEntity.getStatus(),
                userEntity.getEmailVerified(),
                userEntity.getCreatedAt(),
                userEntity.getUpdatedAt()
        );
    }
}
