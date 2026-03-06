package com.digitalbanking.service;

import com.digitalbanking.dto.mapper.UserMapper;
import com.digitalbanking.dto.response.UserProfileResponse;
import com.digitalbanking.exception.ResourceNotFoundException;
import com.digitalbanking.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public UserProfileResponse getProfile(String email) {
        return userRepository.findByEmail(email)
                .map(userMapper::toProfileResponse)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
    }
}
