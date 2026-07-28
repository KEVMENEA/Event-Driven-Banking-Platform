package com.meneabank.account.dto.response;

import com.meneabank.account.dto.request.CustomerSummary;
import com.meneabank.account.entity.AccountStatus;
import com.meneabank.account.entity.AccountType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Service;


public record AccountResponse(
        String accountId,
        String accountNumber,

        AccountType accountType,

        AccountStatus accountStatus,

        String currency,

        CustomerSummary customerSummary


) {
}
