package com.taskmanager.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.taskmanager.dto.Response;

@ControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(Exception.class)
	public ResponseEntity<Response<?>> handleAllException(Exception ex)
	{
		Response<?> response=Response.builder()
				             .statusCode(HttpStatus.INTERNAL_SERVER_ERROR.value())
				             .message(ex.getMessage())
				             .build();
		
		return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
	}
	
	@ExceptionHandler(BadRequestException.class)
	public ResponseEntity<Response<?>> handleBadReqException(BadRequestException ex)
	{
		Response<?> response=Response.builder()
				             .statusCode(HttpStatus.BAD_REQUEST.value())
				             .message(ex.getMessage())
				             .build();
		    return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
	}
	
	@ExceptionHandler(NotFoundException.class)
	public ResponseEntity<Response<?>> handleNotFoundEx(NotFoundException ex)
	{
		Response<?> response=Response.builder()
				             .statusCode(HttpStatus.NOT_FOUND.value())
				             .message(ex.getMessage())
				             .build();
		
		return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
		
    }
}
