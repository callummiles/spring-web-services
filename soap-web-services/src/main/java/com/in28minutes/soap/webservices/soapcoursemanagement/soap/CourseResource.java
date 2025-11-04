package com.in28minutes.soap.webservices.soapcoursemanagement.soap;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.in28minutes.soap.webservices.soapcoursemanagement.soap.bean.Course;
import com.in28minutes.soap.webservices.soapcoursemanagement.soap.exception.CourseNotFoundRestException;
import com.in28minutes.soap.webservices.soapcoursemanagement.soap.service.CourseDetailsService;

@RestController
public class CourseResource {

	private final CourseDetailsService service;

	public CourseResource(CourseDetailsService service) {
		this.service = service;
	}

	@GetMapping("/api/courses")
	public List<Course> retrieveAllCourses() {
		return service.findAll();
	}

	@GetMapping("/api/courses/{id}")
	public Course retrieveCourse(@PathVariable int id) {
		Course course = service.findById(id);
		
		if (course == null)
			throw new CourseNotFoundRestException("id:" + id);
		
		return course;
	}

	@DeleteMapping("/api/courses/{id}")
	public void deleteCourse(@PathVariable int id) {
		service.deleteById(id);
	}

}
