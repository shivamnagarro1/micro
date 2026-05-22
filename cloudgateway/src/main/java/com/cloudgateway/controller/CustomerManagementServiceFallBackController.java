package com.cloudgateway.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dto.ErrorResponse;

/**
 * This class contains the fallback controller method of account management service.
 */
@RestController
public class CustomerManagementServiceFallBackController 
{
    @GetMapping("/customerManagementServiceFallback")
    public ResponseEntity<ErrorResponse> customerManagementServiceFallbackForGet()
    {
        ErrorResponse errorResponse=ErrorResponse.builder()
                                    .errorMessage("Customer Management Service Is Down")
                                    .build();
        return new ResponseEntity<ErrorResponse>
        (errorResponse, HttpStatus.BAD_GATEWAY);
    }

    @PostMapping("/customerManagementServiceFallback")
    public ResponseEntity<ErrorResponse> customerManagementServiceFallbackForPost()
    {
        ErrorResponse errorResponse=ErrorResponse.builder()
                                    .errorMessage("Customer Management Service Is Down")
                                    .build();
        return new ResponseEntity<ErrorResponse>
        (errorResponse, HttpStatus.BAD_GATEWAY);
    }

    @PutMapping("/customerManagementServiceFallback")
    public ResponseEntity<ErrorResponse> customerManagementServiceFallbackForPut()
    {
        ErrorResponse errorResponse=ErrorResponse.builder()
                                    .errorMessage("Customer Management Service Is Down")
                                    .build();
        return new ResponseEntity<ErrorResponse>
        (errorResponse, HttpStatus.BAD_GATEWAY);
    }

    @DeleteMapping("/customerManagementServiceFallback")
    public ResponseEntity<ErrorResponse> customerManagementServiceFallbackForDelete()
    {
        ErrorResponse errorResponse=ErrorResponse.builder()
                                    .errorMessage("Customer Management Service Is Down")
                                    .build();
        return new ResponseEntity<ErrorResponse>
        (errorResponse, HttpStatus.BAD_GATEWAY);
    }
}
