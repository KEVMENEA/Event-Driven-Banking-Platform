package com.meneabank.account.exception;

public class AccountNotFoundException extends RuntimeException{
    public AccountNotFoundException(String accountId) {
        super("Account not Found with Id " + accountId);
    }
}
