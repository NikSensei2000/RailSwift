package com.railswift.exception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.railswift.dto.ErrorResponse;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<ErrorResponse> handleResourceNotFoundException(ResourceNotFoundException ex){
		ErrorResponse response=new ErrorResponse(ex.getMessage(),"400", false);
		return new ResponseEntity<ErrorResponse>(response,HttpStatus.NOT_FOUND);
	}
	
	
//	@ExceptionHandler(ArithmeticException.class)
//	public ResponseEntity<ErrorResponse> handlerArithmaticException(ArithmeticException ex){
//		ErrorResponse response=new ErrorResponse(ex.getMessage(), "400", false);
//		return new ResponseEntity<ErrorResponse>(response,HttpStatus.NOT_FOUND);
//	}
	
	@ExceptionHandler(NotDevideByZero.class)
	public ResponseEntity<ErrorResponse> handlerArithmaticException(NotDevideByZero ex){
		ErrorResponse response=new ErrorResponse(ex.getMessage(), "400", false);
		return new ResponseEntity<ErrorResponse>(response,HttpStatus.NOT_FOUND);
	}
	
	@ExceptionHandler(DataIntegrityViolationException.class)
	public ResponseEntity<ErrorResponse> handlerDataIntegrityViolationException(DataIntegrityViolationException ex){
		ErrorResponse response=new ErrorResponse(ex.getMessage(), "400", false);
		return new ResponseEntity<ErrorResponse>(response,HttpStatus.NOT_FOUND);
	}
	
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Map<String, String>> handleMethodArgumentNotValidException(MethodArgumentNotValidException ex){
		Map<String, String> response=new HashMap<>();
		
		ex.getFieldErrors().forEach(errors->{
			response.put(errors.getField(), errors.getDefaultMessage());
		});
		
//		ex.getBindingResult().getAllErrors().forEach(errors->{
//			String message=errors.getDefaultMessage();
//			String field=((FieldError)errors).getField();
//			response.put(field, message);
//		});
		
//		ErrorResponse response=new ErrorResponse(ex.getMessage(), "400", false);
		return new ResponseEntity<Map<String, String>>(response,HttpStatus.NOT_FOUND);
	}
	
	
	
	
}
