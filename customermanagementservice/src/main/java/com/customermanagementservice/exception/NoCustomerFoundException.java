package com.customermanagementservice.exception;

public class NoCustomerFoundException extends Exception
{
    public NoCustomerFoundException(String exceptionMessage)
    {
        super(exceptionMessage);
    }
}
