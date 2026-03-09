package com.Task.Task.exception;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.Task.Task.response.ErrorResponse;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	
	//	validation 
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Map<String, String >> handleValidationError(
			MethodArgumentNotValidException ex) {
		
		Map<String, String> errors = new HashMap<>();
		
		ex.getBindingResult()
		  .getFieldErrors()
		  .forEach(error ->
		            errors.put(error.getField(), error.getDefaultMessage())
		 );
		  
		  return new ResponseEntity<>(errors, HttpStatus.INTERNAL_SERVER_ERROR);
	}
	
	// ResourceNotFoundException
	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<ErrorResponse> handleResourceNotFoundException(ResourceNotFoundException ex){
		
	
		ErrorResponse errorResponse = new ErrorResponse(
				HttpStatus.NOT_FOUND.value(),
				ex.getMessage(),
				LocalDateTime.now()		
				);
		
		return new ResponseEntity<>(errorResponse,HttpStatus.NOT_FOUND);
		
	}
	
	//   DATABASE ERRORS
		@ExceptionHandler(DatabaseException.class)
	    public ResponseEntity<ErrorResponse> handleDatabaseException(
	            DatabaseException ex) {
			
			
			ErrorResponse error = new ErrorResponse(
	                HttpStatus.INTERNAL_SERVER_ERROR.value(),
	                ex.getMessage(),
	                LocalDateTime.now()
	        );

	        return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
	    }
	    
		
//		   Duplicate ResourceEXCEPTION 
	    @ExceptionHandler(DuplicateResourceException.class)
	    public ResponseEntity<ErrorResponse>handleDuplicate(DuplicateResourceException ex){
	    	
	    	 
	    	ErrorResponse error = new ErrorResponse(
	                HttpStatus.CONFLICT.value(),
	                ex.getMessage(),
	                LocalDateTime.now()
	                     );
	    	 // Return the error response to the client
	    	return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
	    	
	    }
	

}
