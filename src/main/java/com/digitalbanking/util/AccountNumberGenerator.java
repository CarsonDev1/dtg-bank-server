package com.digitalbanking.util;

import com.digitalbanking.repository.AccountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.concurrent.ThreadLocalRandom;

@Component
@RequiredArgsConstructor
public class AccountNumberGenerator {

    private final AccountRepository accountRepository;

    public String generate() {
        String number;
        do {
            long raw = ThreadLocalRandom.current().nextLong(1_000_000_000L, 10_000_000_000L);
            number = String.valueOf(raw);
        } while (accountRepository.existsByAccountNumber(number));
        return number;
    }
}
