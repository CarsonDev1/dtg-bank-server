package com.digitalbanking.service;

import com.digitalbanking.dto.mapper.AccountMapper;
import com.digitalbanking.dto.response.AccountResponse;
import com.digitalbanking.entity.User;
import com.digitalbanking.exception.BadRequestException;
import com.digitalbanking.exception.ResourceNotFoundException;
import com.digitalbanking.repository.AccountRepository;
import com.digitalbanking.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AccountService {

    private final AccountRepository accountRepository;
    private final UserRepository userRepository;
    private final AccountMapper accountMapper;

    public List<AccountResponse> getAccountsByUser(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        return accountMapper.toResponseList(accountRepository.findByUser(user));
    }

    public AccountResponse getAccountById(UUID id, String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        return accountRepository.findById(id)
                .map(account -> {
                    if (!account.getUser().getId().equals(user.getId())) {
                        throw new BadRequestException("Account does not belong to current user");
                    }
                    return accountMapper.toResponse(account);
                })
                .orElseThrow(() -> new ResourceNotFoundException("Account not found"));
    }
}
