package com.digitalbanking.service;

import com.digitalbanking.dto.mapper.UserMapper;
import com.digitalbanking.dto.request.LoginRequest;
import com.digitalbanking.dto.request.RegisterRequest;
import com.digitalbanking.dto.response.AuthResponse;
import com.digitalbanking.entity.Account;
import com.digitalbanking.entity.User;
import com.digitalbanking.exception.DuplicateResourceException;
import com.digitalbanking.repository.AccountRepository;
import com.digitalbanking.repository.UserRepository;
import com.digitalbanking.security.JwtService;
import com.digitalbanking.util.AccountNumberGenerator;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final AccountRepository accountRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;
    private final UserMapper userMapper;
    private final AccountNumberGenerator accountNumberGenerator;

    @Transactional
    public AuthResponse register(RegisterRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new DuplicateResourceException("Email already in use");
        }
        if (userRepository.existsByPhone(request.getPhone())) {
            throw new DuplicateResourceException("Phone number already in use");
        }

        User user = User.builder()
                .fullName(request.getFullName())
                .email(request.getEmail())
                .phone(request.getPhone())
                .password(passwordEncoder.encode(request.getPassword()))
                .dateOfBirth(request.getDateOfBirth())
                .role(User.Role.USER)
                .status(User.Status.ACTIVE)
                .build();
        user = userRepository.save(user);

        Account account = Account.builder()
                .accountNumber(accountNumberGenerator.generate())
                .accountType(Account.AccountType.SAVINGS)
                .user(user)
                .build();
        accountRepository.save(account);

        String token = jwtService.generateToken(user);
        return userMapper.toAuthResponse(user, token, jwtService.getExpiration());
    }

    public AuthResponse login(LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
        );
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow();
        String token = jwtService.generateToken(user);
        return userMapper.toAuthResponse(user, token, jwtService.getExpiration());
    }
}
