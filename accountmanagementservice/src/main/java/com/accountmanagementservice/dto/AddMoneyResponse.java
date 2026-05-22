package com.accountmanagementservice.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class AddMoneyResponse 
{
    private int accountNumber;
    private long amountAdded;
    private long totalAvailableAmount;
}
