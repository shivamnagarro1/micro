package com.customermanagementservice.exceptionhandler;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.customermanagementservice.exception.CustomerAlreadyExistException;
import com.customermanagementservice.exception.NoCustomerFoundException;
import com.customermanagementservice.exception.ServiceUnavailableException;
import com.dto.ErrorResponse;

@RestControllerAdvice
public class CustomerManagementExceptionHandler 
{
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorResponse>handleHttpMessageNotReadableException()
    {
        ErrorResponse errorResponse=ErrorResponse.builder()
                                    .errorMessage("Required Request Body Is Missing")
                                    .build();
        return new ResponseEntity<ErrorResponse>(errorResponse, HttpStatus.BAD_REQUEST);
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

    @ExceptionHandler(CustomerAlreadyExistException.class)
    public ResponseEntity<ErrorResponse>handleCustomerAlreadyExistException(CustomerAlreadyExistException exception)
    {
        ErrorResponse errorResponse=ErrorResponse.builder()
                                    .errorMessage(exception.getMessage())
                                    .build();
        return new ResponseEntity<ErrorResponse>(errorResponse, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(NoCustomerFoundException.class)
    public ResponseEntity<ErrorResponse>handle(NoCustomerFoundException exception)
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
        return new ResponseEntity<ErrorResponse>(errorResponse,HttpStatus.BAD_GATEWAY);
    }
}
