package com.cts.springdemo.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cts.springdemo.entities.Course;
import com.cts.springdemo.exceptions.CourseNotFoundException;
import com.cts.springdemo.exceptions.DuplicateCourseFoundException;
import com.cts.springdemo.repos.CourseRepo;

@Service
public class CourseServiceImpl implements CourseService {

	@Autowired
	private CourseRepo courseRepo;
	
	@Override
	public List<Course> getAll() {
		return courseRepo.findAll();
	}

	@Override
	public Course getById(long courseId) throws CourseNotFoundException {
		Optional<Course> courseWrapper = courseRepo.findById(courseId);
		if(!courseWrapper.isPresent()) {
			throw new CourseNotFoundException("No Course with id: "+courseId+" found!");
		}
		
		return courseWrapper.get();
	}

	@Override
	public void removeById(long courseId) throws CourseNotFoundException {
		if(!courseRepo.existsById(courseId)) {
			throw new CourseNotFoundException("No Course with id: "+courseId+" found!");
		}
		courseRepo.deleteById(courseId);
	}

	@Override
	public Course add(Course course) throws DuplicateCourseFoundException {
		if(course!=null) {
			if(courseRepo.existsById(course.getCourseId())) {
				throw new DuplicateCourseFoundException();
			}
			
			course = courseRepo.save(course);
		}
		return course;
	}

	@Override
	public Course modify(Course course) throws CourseNotFoundException {
		if(course!=null) {
			if(!courseRepo.existsById(course.getCourseId())) {
				throw new CourseNotFoundException("No Course with id: "+course.getCourseId()+" found!");
			}
			
			course = courseRepo.save(course);
		}
		return course;
	}

}
