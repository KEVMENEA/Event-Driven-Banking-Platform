package com.meneabank.account.service.impl;

import com.meneabank.account.dto.request.AccountStatusUpdate;
import com.meneabank.account.dto.request.OpenAccountRequest;
import com.meneabank.account.dto.response.AccountResponse;
import com.meneabank.account.entity.Account;
import com.meneabank.account.entity.AccountStatus;
import com.meneabank.account.entity.Customer;
import com.meneabank.account.exception.AccountNotFoundException;
import com.meneabank.account.exception.CustomerNotFoundException;
import com.meneabank.account.mapper.AccountMapper;
import com.meneabank.account.repository.AccountRepository;
import com.meneabank.account.repository.CustomerRepository;
import com.meneabank.account.service.AccountService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@AllArgsConstructor
@Slf4j
public class AccountServiceImpl implements AccountService {

    private final AccountRepository accountRepository;
    private final CustomerRepository customerRepository;
    private final AccountMapper accountMapper;

    @Override
    public AccountResponse openAccount(OpenAccountRequest request) {
        Customer customer = customerRepository.findById(request.getCustomerId())
                .orElseThrow(() ->
                        new CustomerNotFoundException(request.getCustomerId()));

        Account account = accountMapper.toEntity(request);

        account.setCustomer(customer);
        account.setAccountNumber(UUID.randomUUID().toString());

        account.setAccountStatus(AccountStatus.ACTIVE);

        Account savedAccount = accountRepository.save(account);

        return accountMapper.toResponse(savedAccount);
    }

    @Override
    public AccountResponse getAccount(UUID accountId) {
        Account account = accountRepository.findById(accountId)
                .orElseThrow(() -> new RuntimeException("Account not found"));

        return accountMapper.toResponse(account);
    }

    @Override
    public List<AccountResponse> getAccounts(UUID customerId) {

        return accountRepository.findAll()
                .stream()
                .map(accountMapper::toResponse)
                .toList();
    }

    @Override
    public void closeAccount(UUID accountId) {
        accountRepository.deleteById(accountId);
    }

    @Override
    public AccountResponse updateAccount(UUID accountId, AccountStatusUpdate request) {

        Account account = accountRepository.findById(accountId)
                .orElseThrow(() -> new AccountNotFoundException(accountId.toString()));

        if (request.getAccountStatus() != null) {
            account.setAccountStatus(request.getAccountStatus());
        }

        Account updatedAccount = accountRepository.save(account);

        return accountMapper.toResponse(updatedAccount);
    }
}
