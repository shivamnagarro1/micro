package com.customermanagementservice.exception;

public class InvalidRequestBodyException extends Exception
{
    public InvalidRequestBodyException(String exceptionMessage)
    {
        super(exceptionMessage);
    }
}
