package com.meneabank.account.dto.request;

public record CustomerSummary (
        String id,
        String firstName,
        String lastName,
        String email
){
}
