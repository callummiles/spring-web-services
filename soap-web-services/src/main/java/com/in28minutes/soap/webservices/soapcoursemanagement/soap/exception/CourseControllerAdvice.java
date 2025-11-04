package com.in28minutes.soap.webservices.soapcoursemanagement.soap.exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

@RestControllerAdvice
public class CourseControllerAdvice {

	@ExceptionHandler(Exception.class)
	public final ResponseEntity<ErrorDetails> handleAllExceptions(Exception ex, WebRequest request) {
		ErrorDetails errorDetails = new ErrorDetails(
			LocalDateTime.now(), 
			ex.getMessage(), 
			request.getDescription(false)
		);
		
		return new ResponseEntity<>(errorDetails, HttpStatus.INTERNAL_SERVER_ERROR);
	}

	@ExceptionHandler(CourseNotFoundException.class)
	public final ResponseEntity<ErrorDetails> handleCourseNotFoundException(Exception ex, WebRequest request) {
		ErrorDetails errorDetails = new ErrorDetails(
			LocalDateTime.now(), 
			ex.getMessage(), 
			request.getDescription(false)
		);
		
		return new ResponseEntity<>(errorDetails, HttpStatus.NOT_FOUND);
	}
}
