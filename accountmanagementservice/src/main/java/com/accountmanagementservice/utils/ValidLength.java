package com.accountmanagementservice.utils;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

import com.accountmanagementservice.utils.validator.LengthValidator;

@Documented
@Constraint(validatedBy = LengthValidator.class)
@Target({ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidLength 
{
    String message() default "Must be of minimum 6 length";
    int min() default 3;
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}