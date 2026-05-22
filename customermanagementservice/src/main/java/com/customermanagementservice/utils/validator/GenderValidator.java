package com.customermanagementservice.utils.validator;

import java.util.Arrays;
import java.util.List;

import com.customermanagementservice.utils.ValidGender;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class GenderValidator implements ConstraintValidator<ValidGender, String>
{
    @Override
    public boolean isValid(String gender, ConstraintValidatorContext context) 
    {
        List<String>genderType=Arrays.asList("FEMALE","MALE","OTHER");
        return genderType.contains(gender.toUpperCase());
    }
}
