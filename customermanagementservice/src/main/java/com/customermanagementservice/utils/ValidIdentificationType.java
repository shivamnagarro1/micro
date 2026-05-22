package com.customermanagementservice.utils;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

import com.customermanagementservice.utils.validator.IdentificationTypeValidator;

@Documented
@Constraint(validatedBy = IdentificationTypeValidator.class)
@Target({ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidIdentificationType 
{
    String message() default "Invalid Identification Type";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
