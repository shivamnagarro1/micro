package com.accountmanagementservice.dto;

import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

@Data
public class AccountRequest 
{
    @NotEmpty
    private int customerId;

    @NotEmpty
    private String accountType;

    @NotEmpty
    private String ifscCode;
}
