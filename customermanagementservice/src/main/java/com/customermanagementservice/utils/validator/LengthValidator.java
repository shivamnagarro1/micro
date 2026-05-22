package com.customermanagementservice.utils.validator;

import com.customermanagementservice.utils.Validlength;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class LengthValidator implements ConstraintValidator<Validlength, String>
{
    private int expectedLength;

    @Override
    public void initialize(Validlength constraintAnnotation) {
        this.expectedLength = constraintAnnotation.min();
    }

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        return value != null && value.length()>=expectedLength;
    }
}
