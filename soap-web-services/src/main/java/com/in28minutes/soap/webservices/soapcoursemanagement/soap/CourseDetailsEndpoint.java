package com.in28minutes.soap.webservices.soapcoursemanagement.soap;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.in28minutes.soap.webservices.soapcoursemanagement.soap.bean.Course;
import com.in28minutes.soap.webservices.soapcoursemanagement.soap.exception.CourseNotFoundException;
import com.in28minutes.soap.webservices.soapcoursemanagement.soap.service.CourseDetailsService;
import com.in28minutes.soap.webservices.soapcoursemanagement.soap.service.CourseDetailsService.Status;

@RestController
public class CourseDetailsEndpoint {

	@Autowired
	CourseDetailsService service;

	@GetMapping("/courses/{id}")
	public Course getCourse(@PathVariable int id) {
		Course course = service.findById(id);
		
		if (course == null)
			throw new CourseNotFoundException("Invalid Course Id " + id);
		
		return course;
	}

	@GetMapping("/courses")
	public List<Course> getAllCourses() {
		return service.findAll();
	}

	@DeleteMapping("/courses/{id}")
	public void deleteCourse(@PathVariable int id) {
		Status status = service.deleteById(id);
		
		if (status == Status.FAILURE)
			throw new CourseNotFoundException("Invalid Course Id " + id);
	}
}
