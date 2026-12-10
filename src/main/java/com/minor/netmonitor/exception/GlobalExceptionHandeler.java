package com.minor.netmonitor.exception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.messaging.handler.annotation.support.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.minor.netmonitor.dto.ErrorResponse;


@RestControllerAdvice
public class GlobalExceptionHandeler {

	//404
	@ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleNotFound(ResourceNotFoundException ex) {
        ErrorResponse body = new ErrorResponse(404, "Not Found", ex.getMessage(),null);
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(body);
    }
	
	//409
	@ExceptionHandler(DuplicateResourceException.class)
	public ResponseEntity<ErrorResponse> handleDuplicate (ResourceNotFoundException ex){
		ErrorResponse body = new ErrorResponse(409, "Duplicate Resources", ex.getMessage(), null);
		return ResponseEntity.status(HttpStatus.CONFLICT).body(body);
		
	}
	
	// 400: business rule broken
    @ExceptionHandler(InvalidRequestException.class)
    public ResponseEntity<ErrorResponse> handleInvalid(InvalidRequestException ex) {
        ErrorResponse body = new ErrorResponse(400, "Bad Request", ex.getMessage(), null);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body);
    }
    
    // 400: @Valid failed
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidation(MethodArgumentNotValidException ex) {
        Map<String, String> details = new HashMap<>();
        ex.getBindingResult().getFieldErrors()
          .forEach(err -> details.put(err.getField(), err.getDefaultMessage()));

        ErrorResponse body = new ErrorResponse(400, "Bad Request", "Validation failed", details);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body);
    }
    
    // 400: JSON not readable
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorResponse> handleBadJson(HttpMessageNotReadableException ex){
    	ErrorResponse body = new ErrorResponse(400, "Bad Request", "Invalid value or malformed JSON", null);
    	return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body);
    }
}
















