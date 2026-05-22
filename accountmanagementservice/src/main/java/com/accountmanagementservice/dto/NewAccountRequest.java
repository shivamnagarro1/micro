package com.accountmanagementservice.dto;

import com.accountmanagementservice.utils.ValidAccountType;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class NewAccountRequest 
{
    @NotBlank
    private String identificationID;

    @ValidAccountType
    private String accountType;
}
