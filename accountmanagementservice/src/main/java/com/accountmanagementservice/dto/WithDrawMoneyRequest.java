package com.accountmanagementservice.dto;

import com.accountmanagementservice.utils.ValidLength;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class WithDrawMoneyRequest 
{
    @NotNull
    private int accountNumber;

    @ValidLength(min=6)
    private String identificationNumber;

    @Min(100)
    private long amountToBeWithDrawn;
}
