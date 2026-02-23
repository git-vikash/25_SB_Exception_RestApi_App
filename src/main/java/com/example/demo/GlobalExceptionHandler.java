package com.example.demo;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
	@ExceptionHandler(value=UserNotFoundException.class)
	public ResponseEntity<CustomExceptionType> handleUserException(UserNotFoundException e) {
		CustomExceptionType ce=new CustomExceptionType();
		ce.setExceptionCode("SB002");
		ce.setExceptionMessage(e.getMessage());
		ce.setExceptionDate(LocalDateTime.now().toString());
		
		return new ResponseEntity<CustomExceptionType>(ce,HttpStatus.BAD_REQUEST);
	}

	@ExceptionHandler(value=Exception.class)
	public ResponseEntity<CustomExceptionType> handleException(Exception e) {
		CustomExceptionType ce=new CustomExceptionType();
		ce.setExceptionCode("SB001");
		ce.setExceptionMessage(e.getMessage());
		ce.setExceptionDate(LocalDateTime.now().toString());
		
		return new ResponseEntity<CustomExceptionType>(ce,HttpStatus.INTERNAL_SERVER_ERROR);
	}
}
