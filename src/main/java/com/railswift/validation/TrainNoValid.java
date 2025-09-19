package com.railswift.validation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

@Constraint(validatedBy =TrainNoValidator.class ) //this is my validator class
@Target({ElementType.FIELD}) // kaha use hoga (field )class method
@Retention(RetentionPolicy.RUNTIME) // kb tk ye chlega (zinda rhega ) 
public @interface TrainNoValid {

	String message()default"train number start with 0 and it should 3 digit";
	Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
	
}
