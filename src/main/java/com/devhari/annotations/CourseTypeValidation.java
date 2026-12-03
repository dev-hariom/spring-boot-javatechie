package com.devhari.annotations;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;


@Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = CourseTypeValidator.class)
@Documented
public @interface CourseTypeValidation{

    Class<? extends Enum<?>> enumClass();

    boolean ignoreCase() default true;

    String message() default "Invalid value. Must be one of the allowed enum values";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
