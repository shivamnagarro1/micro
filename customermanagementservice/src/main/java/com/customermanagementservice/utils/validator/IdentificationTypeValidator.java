package com.customermanagementservice.utils.validator;

import java.util.Arrays;
import java.util.List;


import com.customermanagementservice.utils.ValidIdentificationType;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class IdentificationTypeValidator implements ConstraintValidator<ValidIdentificationType, String> 
{

    @Override
    public boolean isValid(String identificationType, ConstraintValidatorContext context) 
    {
        List<String>supportedIdentificationType=Arrays.asList
        (
            "AADHAR", "PAN", "DRIVING LICENCE", "VOTER ID"
        );
        return supportedIdentificationType.contains(identificationType.toUpperCase());
    }
}
