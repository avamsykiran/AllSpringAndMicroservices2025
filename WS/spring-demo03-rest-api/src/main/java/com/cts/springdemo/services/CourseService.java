package com.cts.springdemo.services;

import java.util.List;

import com.cts.springdemo.entities.Course;
import com.cts.springdemo.exceptions.NotFoundException;
import com.cts.springdemo.exceptions.InvalidDetailsException;

public interface CourseService {

	List<Course> getAll();
	Course getById(long courseId) throws NotFoundException;
	void removeById(long courseId) throws NotFoundException;
	Course add(Course course) throws InvalidDetailsException;
	Course modify(Course course) throws NotFoundException;
	
}
