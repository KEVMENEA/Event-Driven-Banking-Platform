package com.meneabank.account.dto.response;

import com.meneabank.account.dto.request.AccountSummary;
import com.meneabank.account.entity.CustomerStatus;

import java.util.List;
import java.util.UUID;

public record CustomerResponse(

        UUID id,

        String firstName,

        String lastName,

        String email,

        String phone,

        CustomerStatus status,

        List<AccountSummary> accounts

){}