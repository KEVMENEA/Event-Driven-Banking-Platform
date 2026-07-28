package com.meneabank.account.dto.request;

import com.meneabank.account.entity.AccountStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AccountStatusUpdate {
    AccountStatus accountStatus;
}
