package com.railswift.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class TrainNoValidator implements ConstraintValidator<TrainNoValid, String> {

	@Override
	public boolean isValid(String value, ConstraintValidatorContext context) {
        if (value == null) return false; // null allowed nahi
        return value.matches("^0\\d{3}$"); // must start with 0 and have 10 digits
	}

}
