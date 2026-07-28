package com.meneabank.account.mapper;

import com.meneabank.account.dto.request.CustomerSummary;
import com.meneabank.account.dto.request.OpenAccountRequest;
import com.meneabank.account.dto.response.CustomerResponse;
import com.meneabank.account.entity.Customer;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CustomerMapper {

    Customer toEntity(OpenAccountRequest request);

    CustomerResponse toResponse(Customer customer);

    CustomerSummary toCustomerSummary(Customer customer);


}
