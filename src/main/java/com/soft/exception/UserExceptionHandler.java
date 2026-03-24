package com.soft.exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import jakarta.servlet.http.HttpServletRequest;

@RestControllerAdvice
public class UserExceptionHandler {

	
	@ExceptionHandler(UserNotFoundException.class)
	public ResponseEntity<UserResponse> userNotfoundExceptionHandle(UserNotFoundException ex, HttpServletRequest req){
		
		UserResponse response = new UserResponse();
		response.setTimestamp(LocalDateTime.now());
		response.setStatus(HttpStatus.NOT_FOUND.value());
		response.setError(HttpStatus.NOT_FOUND.getReasonPhrase());
		response.setMessage(ex.getMessage());
		response.setPath(req.getRequestURI());
		
		return new ResponseEntity<>(response,HttpStatus.NOT_FOUND);
	}
	
	@ExceptionHandler(InvalidUserCredetials.class)
	public ResponseEntity<UserResponse> invalidUserCredExceptionHandle(InvalidUserCredetials ex, HttpServletRequest req){
		
		UserResponse response = new UserResponse();
		response.setTimestamp(LocalDateTime.now());
		response.setStatus(HttpStatus.BAD_REQUEST.value());
		response.setError(HttpStatus.BAD_REQUEST.getReasonPhrase());
		response.setMessage(ex.getMessage());
		response.setPath(req.getRequestURI());
		
		return new ResponseEntity<>(response,HttpStatus.BAD_REQUEST);
	}
	
	
	
}
