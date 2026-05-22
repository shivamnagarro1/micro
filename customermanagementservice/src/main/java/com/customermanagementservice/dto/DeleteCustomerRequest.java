package com.customermanagementservice.dto;

import lombok.Data;

@Data
public class DeleteCustomerRequest 
{
    private String identificationID;
    private String email;
}
