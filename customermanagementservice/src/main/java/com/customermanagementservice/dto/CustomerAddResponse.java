package com.customermanagementservice.dto;

import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class CustomerAddResponse 
{
    private String firstName;
    private String lastName;
    private String accountNumber;
    private String ifscCode;
}
