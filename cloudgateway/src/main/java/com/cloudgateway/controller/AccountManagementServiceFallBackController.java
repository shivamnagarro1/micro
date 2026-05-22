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
public class AccountManagementServiceFallBackController 
{
    @GetMapping("/accountManagementServiceFallback")
    public ResponseEntity<ErrorResponse> accountManagementServiceFallbackForGet()
    {
        ErrorResponse errorResponse=ErrorResponse.builder()
                                .errorMessage("Account Management Service Is Down")
                                .build();
        return new ResponseEntity<ErrorResponse>
        (errorResponse, HttpStatus.BAD_GATEWAY);
    }

    @PostMapping("/accountManagementServiceFallback")
    public ResponseEntity<ErrorResponse> accountManagementServiceFallbackForPost()
    {
        ErrorResponse errorResponse=ErrorResponse.builder()
                                .errorMessage("Account Management Service Is Down")
                                .build();
        return new ResponseEntity<ErrorResponse>
        (errorResponse, HttpStatus.BAD_GATEWAY);
    }

    @PutMapping("/accountManagementServiceFallback")
    public ResponseEntity<ErrorResponse> accountManagementServiceFallbackForPut()
    {
        ErrorResponse errorResponse=ErrorResponse.builder()
                                .errorMessage("Account Management Service Is Down")
                                .build();
        return new ResponseEntity<ErrorResponse>
        (errorResponse, HttpStatus.BAD_GATEWAY);
    }

    @DeleteMapping("/accountManagementServiceFallback")
    public ResponseEntity<ErrorResponse> accountManagementServiceFallbackForDelete()
    {
        ErrorResponse errorResponse=ErrorResponse.builder()
                                .errorMessage("Account Management Service Is Down")
                                .build();
        return new ResponseEntity<ErrorResponse>
        (errorResponse, HttpStatus.BAD_GATEWAY);
    }

}
