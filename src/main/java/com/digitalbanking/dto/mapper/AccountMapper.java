package com.digitalbanking.dto.mapper;

import com.digitalbanking.dto.response.AccountResponse;
import com.digitalbanking.entity.Account;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface AccountMapper {

    @Mapping(target = "accountType", expression = "java(account.getAccountType().name())")
    @Mapping(target = "status", expression = "java(account.getStatus().name())")
    AccountResponse toResponse(Account account);

    List<AccountResponse> toResponseList(List<Account> accounts);
}
