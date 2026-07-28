package com.meneabank.account.exception;

import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public class CustomerNotFoundException extends RuntimeException{
    public CustomerNotFoundException(@NotNull UUID accountId) {
        super("Account not Found with Id " + accountId);
    }
}
