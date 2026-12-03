package com.devhari.annotations;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.util.Arrays;
import java.util.List;

public class CourseTypeValidator implements ConstraintValidator<CourseTypeValidation,String> {

    private List<String> acceptedValues;
    private boolean ignoreCase;

    @Override
    public void initialize(CourseTypeValidation annotation){
        this.ignoreCase = annotation.ignoreCase();
        this.acceptedValues = Arrays.stream(annotation.enumClass().getEnumConstants()).map(Enum::name).toList();

    }

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {

        if(ignoreCase){
            acceptedValues.stream().anyMatch(v->v.equalsIgnoreCase(value));
        }
        return acceptedValues.contains(value);
    }
}
