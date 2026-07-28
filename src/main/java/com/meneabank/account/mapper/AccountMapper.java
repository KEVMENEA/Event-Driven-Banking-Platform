package com.meneabank.account.mapper;

import com.meneabank.account.dto.request.OpenAccountRequest;
import com.meneabank.account.dto.response.AccountResponse;
import com.meneabank.account.entity.Account;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AccountMapper {
    Account toEntity(OpenAccountRequest request);

    AccountResponse toResponse(Account account);

}
