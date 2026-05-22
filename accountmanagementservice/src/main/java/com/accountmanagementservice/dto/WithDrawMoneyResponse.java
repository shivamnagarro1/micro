package com.accountmanagementservice.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class WithDrawMoneyResponse 
{
    private int accountNumber;
    private long amountWithDrawn;
    private long totalAvailableAmount;
}
