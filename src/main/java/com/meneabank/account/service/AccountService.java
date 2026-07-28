package com.meneabank.account.service;

import com.meneabank.account.dto.request.AccountStatusUpdate;
import com.meneabank.account.dto.request.OpenAccountRequest;
import com.meneabank.account.dto.response.AccountResponse;

import java.util.List;
import java.util.UUID;

public interface AccountService {


    AccountResponse openAccount(OpenAccountRequest request);

    AccountResponse getAccount(UUID accountId);
    List<AccountResponse> getAccounts(UUID customerId);

    void closeAccount(UUID accountId);

    AccountResponse updateAccount( UUID accountId, AccountStatusUpdate accountStatusUpdate);
}
