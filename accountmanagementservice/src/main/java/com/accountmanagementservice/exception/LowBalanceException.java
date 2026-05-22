package com.accountmanagementservice.exception;

public class LowBalanceException extends Exception
{
    public LowBalanceException(String message)
    {
        super(message);
    }
}
