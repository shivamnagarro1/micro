package com.customermanagementservice.utils.validator;

import java.util.Arrays;
import java.util.List;

import com.customermanagementservice.utils.ValidAccountType;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class AccountTypeValidator implements ConstraintValidator<ValidAccountType, String> 
{
    @Override
    public boolean isValid(String accountType, ConstraintValidatorContext context) 
    {
        List<String>validAccountType=Arrays.asList("SALARY","CURRENT","SAVING");
        return validAccountType.contains(accountType.toUpperCase());
    }
}
