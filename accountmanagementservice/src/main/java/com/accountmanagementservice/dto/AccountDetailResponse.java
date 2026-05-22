package com.accountmanagementservice.dto;

import com.accountmanagementservice.entity.Account;
import com.dto.CustomerDTO;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AccountDetailResponse 
{
    private Account accountDetail;
    private CustomerDTO customerDetail;
}
