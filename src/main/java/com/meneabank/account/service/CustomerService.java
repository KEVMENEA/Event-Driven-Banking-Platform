package com.meneabank.account.service;

import com.meneabank.account.dto.request.CustomerUpdateRequest;
import com.meneabank.account.dto.response.CustomerResponse;
import com.meneabank.account.entity.Customer;

import java.util.List;
import java.util.UUID;

public interface CustomerService {

    List<CustomerResponse> getAllCustomer();

    CustomerResponse getCustomer(UUID customerId);
}
