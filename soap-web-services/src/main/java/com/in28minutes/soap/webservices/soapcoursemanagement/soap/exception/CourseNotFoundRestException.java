package com.in28minutes.soap.webservices.soapcoursemanagement.soap.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(code = HttpStatus.NOT_FOUND)
public class CourseNotFoundRestException extends RuntimeException {
	
	public CourseNotFoundRestException(String message) {
		super(message);
	}

}
