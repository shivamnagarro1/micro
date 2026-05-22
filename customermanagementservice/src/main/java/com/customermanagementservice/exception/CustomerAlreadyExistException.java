package com.customermanagementservice.exception;

public class CustomerAlreadyExistException extends Exception
{
    public CustomerAlreadyExistException(String exceptionMessage)
    {
        super(exceptionMessage);
    }
}
