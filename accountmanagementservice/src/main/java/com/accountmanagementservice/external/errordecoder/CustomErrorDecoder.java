package com.accountmanagementservice.external.errordecoder;

import java.io.IOException;

import com.accountmanagementservice.exception.CustomerNotFoundException;
import com.dto.FeignClientErrorResponse;
import com.fasterxml.jackson.databind.ObjectMapper;

import feign.Response;
import feign.codec.ErrorDecoder;

public class CustomErrorDecoder implements ErrorDecoder
{
    /**
     * Error decoder class which helps to retrive and handle the exception
     * occur in the customer management service.
     */
    @Override
    public Exception decode(String arg0, Response response) 
    {
        ObjectMapper objectMapper=new ObjectMapper();
        try 
        {
            FeignClientErrorResponse feignClientErrorResponse=objectMapper.readValue
            (response.body().asInputStream(),FeignClientErrorResponse.class);
            return new CustomerNotFoundException(feignClientErrorResponse.getErrorMessage());
        } 
        catch (IOException e) 
        {
            throw new CustomerNotFoundException("Invalid Customer");
        }
    }
}
