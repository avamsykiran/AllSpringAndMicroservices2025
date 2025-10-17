package com.cts.springdemo.services;

import java.util.List;

import com.cts.springdemo.entities.Course;
import com.cts.springdemo.exceptions.CourseNotFoundException;
import com.cts.springdemo.exceptions.DuplicateCourseFoundException;

public interface CourseService {

	List<Course> getAll();
	Course getById(long courseId) throws CourseNotFoundException;
	void removeById(long courseId) throws CourseNotFoundException;
	Course add(Course course) throws DuplicateCourseFoundException;
	Course modify(Course course) throws CourseNotFoundException;
	
}
