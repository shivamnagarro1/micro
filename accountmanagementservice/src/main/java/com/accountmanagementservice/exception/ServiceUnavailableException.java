package com.accountmanagementservice.exception;

public class ServiceUnavailableException extends Exception
{
    public ServiceUnavailableException(String exception)
    {
        super(exception);
    }
}
