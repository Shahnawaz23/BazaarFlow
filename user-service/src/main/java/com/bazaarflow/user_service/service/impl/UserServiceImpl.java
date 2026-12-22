package com.bazaarflow.user_service.service.impl;

import com.bazaarflow.user_service.dto.request.UpdateUserRequest;
import com.bazaarflow.user_service.dto.request.UserRequest;
import com.bazaarflow.user_service.dto.response.UserResponse;
import com.bazaarflow.user_service.entity.UserEntity;
import com.bazaarflow.user_service.exception.UserAlreadyExistException;
import com.bazaarflow.user_service.exception.UserNotFoundException;
import com.bazaarflow.user_service.mappper.UserMapper;
import com.bazaarflow.user_service.repository.UserRepository;
import com.bazaarflow.user_service.service.UserService;
//import jakarta.transaction.Transactional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Locale;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;
    private static final Logger log = LoggerFactory.getLogger(UserServiceImpl.class);

    public UserServiceImpl(UserRepository userRepository,
                           UserMapper userMapper,
                           PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    @Transactional
    public UserResponse registerUser(UserRequest request) {
        log.info("Testing file logging in BazaarFlow user-service");
        log.info("Registration request received for email: {}", request.email());
        //Normalize email
        String email = request.email().trim().toLowerCase(Locale.ROOT);

        //check whether email already exists
        if(userRepository.existsByEmail(email)) {
            log.warn("Registration failed. Email already exists: {}", email);
            throw new UserAlreadyExistException("An account with this email already exists");
        }

        //Convert request DTO into UserEntity
        UserEntity user = userMapper.toEntity(request);

        //store normalize email
        user.setEmail(email);

        //Hash password before saving
        user.setPassword(passwordEncoder.encode(request.password()));

        UserEntity savedUser = userRepository.save(user);

        return userMapper.toResponse(savedUser);
    }

    @Override
    @Transactional(readOnly = true)
    public UserResponse getUserById(Long id){

        UserEntity user = userRepository.findById(id)
                .orElseThrow(() -> {
                    log.warn("User not found with id: {}", id);
                    return new UserNotFoundException(
                            "User not found with ID: " + id
                    );
                });

        log.info("User retrieved successfully. User ID: {}", id);

        return userMapper.toResponse(user);
    }

    @Override
    @Transactional
    public UserResponse updateUser(Long id, UpdateUserRequest request){

        log.info("User profile update requested for ID: {}", id);

        UserEntity user = userRepository.findById(id)
                .orElseThrow(() -> {
                    log.warn("User update failed. User not found with ID: {}", id);

                    return new UserNotFoundException("User not found with ID: " + id);
                });

        user.setFirstName(request.firstName().trim());
        user.setLastName(request.lastName().trim());
        user.setPhoneNumber(request.phoneNumber().trim());

        UserEntity updatedUser = userRepository.save(user);
        log.info("User updated successfully. User ID: {}", id);

        return userMapper.toResponse(updatedUser);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<UserResponse> getAllUsers(int page, int size, String sortBy, String direction) {

        log.info("Fetching users. Page: {}, Size {}", page, size);

        //Validate pagination
        if(page < 0) {
            throw new IllegalArgumentException("Page cannot be negative");
        }
        if(size < 1 || size > 100) {
            throw new IllegalArgumentException("Size must be between 1 and 100");
        }

        //validate sortable fields
        if(!List.of("id", "firstName", "lastName", "email", "createdAt").contains(sortBy)) {
            throw new IllegalArgumentException("invalid sorting field: " + sortBy);
        }

        //sorting configuration
        Sort sort = direction.equalsIgnoreCase("DESC")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        //create pagination configuration
        Pageable pageable = PageRequest.of(page, size, sort);

        //Fetch users from database
        Page<UserEntity> users = userRepository.findAll(pageable);

        log.info("Successfully retrieved {} users", users.getNumberOfElements());

        return users.map(userMapper::toResponse);

//        Page<UserResponse> userResponses = users.map(
//                user -> userMapper.toResponse(user));
//        return userResponses;
    }

    @Override
    @Transactional
    public String deleteUser(Long id){
        log.info("Deleting user with ID: {}", id);

        UserEntity user = userRepository.findById(id)
                .orElseThrow(() -> { log.warn("User Deletion failed. user ID: {}", id);
                return new UserNotFoundException(
                        "User not found with ID: " + id);
        });

        userRepository.delete(user);

        log.info("Successfully deleted user with ID: {}", id);

        return "User deleted successfully with ID: " + id;
    }
}
