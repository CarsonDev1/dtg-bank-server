package com.digitalbanking.dto.mapper;

import com.digitalbanking.dto.response.AuthResponse;
import com.digitalbanking.dto.response.UserProfileResponse;
import com.digitalbanking.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserMapper {

    @Mapping(target = "id", source = "user.id")
    @Mapping(target = "fullName", source = "user.fullName")
    @Mapping(target = "email", source = "user.email")
    @Mapping(target = "phone", source = "user.phone")
    @Mapping(target = "dateOfBirth", source = "user.dateOfBirth")
    @Mapping(target = "address", source = "user.address")
    @Mapping(target = "createdAt", source = "user.createdAt")
    UserProfileResponse toProfileResponse(User user);

    @Mapping(target = "userId", source = "user.id")
    @Mapping(target = "fullName", source = "user.fullName")
    @Mapping(target = "email", source = "user.email")
    @Mapping(target = "phone", source = "user.phone")
    @Mapping(target = "role", expression = "java(user.getRole().name())")
    @Mapping(target = "token", source = "token")
    @Mapping(target = "tokenType", constant = "Bearer")
    @Mapping(target = "expiresIn", source = "expiresIn")
    AuthResponse toAuthResponse(User user, String token, long expiresIn);
}
