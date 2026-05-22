package com.customermanagementservice.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class DeleteCustomerResponse 
{
    private String email;
}
