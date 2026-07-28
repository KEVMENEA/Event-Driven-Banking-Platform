package com.meneabank.account.dto.request;

import com.meneabank.account.entity.AccountStatus;
import com.meneabank.account.entity.AccountType;

public record AccountSummary(
        String accountId,
        String accountNumber,
        AccountType accountType,

        AccountStatus accountStatus,

        String currency

) {
}
