package com.aciernoantonio.ecommerceapi.service;

import com.aciernoantonio.ecommerceapi.dto.request.UserRequest;
import com.aciernoantonio.ecommerceapi.dto.response.UserResponse;
import com.aciernoantonio.ecommerceapi.entity.User;
import com.aciernoantonio.ecommerceapi.exception.UserAlreadyExistsException;
import com.aciernoantonio.ecommerceapi.exception.UserNotFoundException;
import com.aciernoantonio.ecommerceapi.mapper.UserMapper;
import com.aciernoantonio.ecommerceapi.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public List<UserResponse> getAllUsers() {
        return userRepository.findAll().stream()
                .map(UserMapper::toDTO)
                .toList();
    }

    public UserResponse getUserById(Long id) {
        return UserMapper.toDTO(userRepository.findById(id).orElseThrow(() -> new UserNotFoundException("User not found")));
    }

    public UserResponse saveUser(UserRequest userRequest) {
        if (existsByEmail(userRequest.getEmail())) {
            throw new UserAlreadyExistsException("Email already exists");
        }
        userRequest.setPassword(passwordEncoder.encode(userRequest.getPassword()));
        return UserMapper.toDTO(userRepository.save(UserMapper.toEntity(userRequest)));
    }

    public UserResponse updateUser(Long id, UserRequest userRequest) {
        User existingUser = userRepository.findById(id).orElseThrow(() -> new UserNotFoundException("User not found"));
        if (!existingUser.getEmail().equals(userRequest.getEmail())
                && existsByEmail(userRequest.getEmail())) {
            throw new UserAlreadyExistsException("Email already exists");
        }
        existingUser.setFirstName(userRequest.getFirstName());
        existingUser.setLastName(userRequest.getLastName());
        existingUser.setEmail(userRequest.getEmail());
        existingUser.setPassword(passwordEncoder.encode(userRequest.getPassword()));
        return UserMapper.toDTO(userRepository.save(existingUser));
    }

    public void deleteUser(Long id) {
        if(!userRepository.existsById(id)) {
            throw new UserNotFoundException("User not found");
        }
        userRepository.deleteById(id);
    }

    public boolean existsByEmail(String email) {
        return userRepository.existsByEmail(email);
    }

}
