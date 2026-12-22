package com.example.user_service.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.example.user_service.dto.RegisterUserRequest;
import com.example.user_service.dto.UserResponse;
import com.example.user_service.model.User;
import com.example.user_service.model.UserStatus;

@Mapper(componentModel = "spring", imports = UserStatus.class)
public abstract class UserMapper {
	@Autowired
    protected PasswordEncoder passwordEncoder;

    public abstract UserResponse mapToUserResponse(User user);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "status", expression = "java(UserStatus.ACTIVE)")
    @Mapping(target = "savedAddresses", ignore = true)
    @Mapping(target = "passwordHash", expression = "java(passwordEncoder.encode(request.password()))")
    public abstract User mapToUser(RegisterUserRequest request);
}
