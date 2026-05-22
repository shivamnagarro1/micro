package com.customermanagementservice.utils;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

import com.customermanagementservice.utils.validator.LengthValidator;

@Documented
@Constraint(validatedBy = LengthValidator.class)
@Target({ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface Validlength 
{
    String message() default "Must have the specified length";
    int min() default 3; // Default length is 6
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
