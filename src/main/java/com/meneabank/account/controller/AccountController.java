package com.meneabank.account.controller;

import com.meneabank.account.dto.request.AccountStatusUpdate;
import com.meneabank.account.dto.request.OpenAccountRequest;
import com.meneabank.account.dto.response.AccountResponse;
import com.meneabank.account.service.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/account")
public class AccountController {

    private final AccountService accountService;

    @PostMapping
    public ResponseEntity<AccountResponse> openAccount(@RequestBody OpenAccountRequest request) {
        return ResponseEntity.ok(accountService.openAccount(request));
    }

    @GetMapping("/{accountId}")
    public ResponseEntity<AccountResponse> getAccount(@RequestBody @PathVariable UUID accountId) {
        return ResponseEntity.ok(accountService.getAccount(accountId));

    }

    @GetMapping("/{customerId}")
    public ResponseEntity<List<AccountResponse>> getAccounts(@RequestBody @PathVariable UUID  customerId) {
        return ResponseEntity.ok(accountService.getAccounts(customerId));
    }

    @DeleteMapping("/{accountId}")
    public void closeAccount(@RequestBody @PathVariable UUID accountId) {
        accountService.closeAccount(accountId);
    }

    @PatchMapping("/{accountId}")
    public ResponseEntity<AccountResponse> updateAccount(
            @PathVariable UUID accountId,
            @RequestBody AccountStatusUpdate accountStatusUpdate)  {

        return ResponseEntity.ok(accountService.updateAccount(accountId, accountStatusUpdate));
    }
}
