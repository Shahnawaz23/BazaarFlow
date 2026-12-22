package com.bazaarflow.user_service.service;

import com.bazaarflow.user_service.dto.request.UpdateUserRequest;
import com.bazaarflow.user_service.dto.request.UserRequest;
import com.bazaarflow.user_service.dto.response.UserResponse;
import org.springframework.data.domain.Page;

public interface UserService {

    UserResponse registerUser(UserRequest request);

    UserResponse getUserById(Long id);

    UserResponse updateUser(Long id, UpdateUserRequest request);

    Page<UserResponse> getAllUsers(int page, int size, String sortBy, String direction);

    String deleteUser(Long id);
}
