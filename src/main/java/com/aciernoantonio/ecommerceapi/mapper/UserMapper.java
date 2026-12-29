package com.aciernoantonio.ecommerceapi.mapper;

import com.aciernoantonio.ecommerceapi.dto.request.UserRequest;
import com.aciernoantonio.ecommerceapi.dto.response.UserResponse;
import com.aciernoantonio.ecommerceapi.entity.User;
import com.aciernoantonio.ecommerceapi.enums.Role;

public class UserMapper {

    public static UserResponse toDTO(User user) {
        if(user == null) return null;
        UserResponse userResponse = new UserResponse();
        userResponse.setId(user.getId());
        userResponse.setFirstName(user.getFirstName());
        userResponse.setLastName(user.getLastName());
        userResponse.setEmail(user.getEmail());
        userResponse.setRole(user.getRole());
        return userResponse;
    }

    public static User toEntity(UserRequest userRequest) {
        if(userRequest == null) return null;
        User user = new User();
        user.setFirstName(userRequest.getFirstName());
        user.setLastName(userRequest.getLastName());
        user.setEmail(userRequest.getEmail());
        user.setPassword(userRequest.getPassword());
        user.setRole(Role.USER);
        return user;
    }

}
