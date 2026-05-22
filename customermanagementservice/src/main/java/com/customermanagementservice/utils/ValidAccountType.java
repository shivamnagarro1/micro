package com.customermanagementservice.utils;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

import com.customermanagementservice.utils.validator.AccountTypeValidator;

@Documented
@Constraint(validatedBy = AccountTypeValidator.class)
@Target({ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidAccountType 
{
    String message() default "Invalid Account Type";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
