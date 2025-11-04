package com.in28minutes.soap.webservices.soapcoursemanagement.soap.exception;

public class CourseNotFoundException extends RuntimeException {

	private static final long serialVersionUID = 3518170101751491969L;

	public CourseNotFoundException(String message) {
		super(message);
	}
}
