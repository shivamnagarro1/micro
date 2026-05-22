package com.accountmanagementservice.utils.validator;

import com.accountmanagementservice.utils.ValidLength;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

/**
 * Customer Validator logic checks for the min length of the property.
 */
public class LengthValidator implements ConstraintValidator<ValidLength, String>
{
    private int expectedLength;

    @Override
    public void initialize(ValidLength constraintAnnotation) {
        this.expectedLength = constraintAnnotation.min();
    }

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        return value != null && value.length()>=expectedLength;
    }
}
