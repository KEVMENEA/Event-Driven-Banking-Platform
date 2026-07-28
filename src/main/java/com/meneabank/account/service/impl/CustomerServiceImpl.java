package com.meneabank.account.service.impl;

import com.meneabank.account.dto.request.CustomerUpdateRequest;
import com.meneabank.account.dto.response.CustomerResponse;
import com.meneabank.account.entity.Customer;
import com.meneabank.account.mapper.CustomerMapper;
import com.meneabank.account.repository.CustomerRepository;
import com.meneabank.account.service.CustomerService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@AllArgsConstructor
@Slf4j
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;
    private final CustomerMapper customerMapper;


    @Override
    public List<CustomerResponse> getAllCustomer() {
        return customerRepository.findAll()
                .stream()
                .map(customerMapper::toResponse)
                .toList();
    }

    @Override
    public CustomerResponse getCustomer(UUID customerId) {
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        return customerMapper.toResponse(customer);
    }
}
