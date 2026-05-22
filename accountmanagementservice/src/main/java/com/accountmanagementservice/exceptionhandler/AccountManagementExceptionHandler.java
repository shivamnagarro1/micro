package com.accountmanagementservice.exceptionhandler;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.accountmanagementservice.exception.AccountNumberNotFoundException;
import com.accountmanagementservice.exception.CustomerNotFoundException;
import com.accountmanagementservice.exception.InvalidCustomerDetailException;
import com.accountmanagementservice.exception.LowBalanceException;
import com.accountmanagementservice.exception.ServiceUnavailableException;
import com.dto.ErrorResponse;

@RestControllerAdvice
public class AccountManagementExceptionHandler 
{
    @ExceptionHandler(InvalidCustomerDetailException.class)
    public ResponseEntity<ErrorResponse>handleInvalidCustomerDetailException(InvalidCustomerDetailException exception)
    {
        ErrorResponse errorResponse=ErrorResponse.builder()
                                .errorMessage(exception.getMessage())
                                .build();

        return new ResponseEntity<ErrorResponse>(errorResponse, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(LowBalanceException.class)
    public ResponseEntity<ErrorResponse>handleLowBalanceException(LowBalanceException exception)
    {
        ErrorResponse errorResponse=ErrorResponse.builder()
                                    .errorMessage(exception.getMessage())
                                    .build();

        return new ResponseEntity<ErrorResponse>(errorResponse, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(AccountNumberNotFoundException.class)
    public ResponseEntity<ErrorResponse>handleAccountNumberNotFoundException(AccountNumberNotFoundException exception)
    {
        ErrorResponse errorResponse=ErrorResponse.builder()
                                    .errorMessage(exception.getMessage())
                                    .build();

        return new ResponseEntity<ErrorResponse>(errorResponse, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(ServiceUnavailableException.class)
    public ResponseEntity<ErrorResponse>handleServiceUnavailableException(ServiceUnavailableException exception)
    {
        ErrorResponse errorResponse=ErrorResponse.builder()
                                    .errorMessage(exception.getMessage())
                                    .build();
        return new ResponseEntity<ErrorResponse>(errorResponse, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(CustomerNotFoundException.class)
    public ResponseEntity<ErrorResponse>handleCustomerNotFoundException(CustomerNotFoundException exception)
    {
        ErrorResponse errorResponse=ErrorResponse.builder()
                                    .errorMessage(exception.getMessage())
                                    .build();
        return new ResponseEntity<ErrorResponse>(errorResponse, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String,String>>handleInvalidArgument(MethodArgumentNotValidException exception)
    {
        Map<String,String>errorMap=new HashMap<>();
        exception.getBindingResult().getFieldErrors().forEach(error->
        {
            errorMap.put(error.getField(),error.getDefaultMessage());
        });
        return new ResponseEntity<Map<String,String>>(errorMap, HttpStatus.BAD_REQUEST);
    }
}
