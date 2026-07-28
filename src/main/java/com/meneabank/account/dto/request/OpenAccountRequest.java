package com.meneabank.account.dto.request;

import com.meneabank.account.entity.AccountType;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.Currency;
import java.util.UUID;
import java.util.spi.CurrencyNameProvider;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class OpenAccountRequest {

    @NotNull
    private UUID customerId;

    @NotNull
    private String accountId;

    @NotNull
    private AccountType accountType;

    @NotNull
    private Currency currency;

    @PositiveOrZero
    private BigDecimal initialDeposit;
}
