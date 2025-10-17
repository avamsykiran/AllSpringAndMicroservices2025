package com.cts.springdemo.services;

import java.util.List;

import com.cts.springdemo.entities.Gender;
import com.cts.springdemo.entities.Student;
import com.cts.springdemo.exceptions.InvalidDetailsException;
import com.cts.springdemo.exceptions.NotFoundException;

public interface StudentService {

	List<Student> getAll();

	List<Student> getAllByGender(Gender gender);

	List<Student> getAllByCourseTitle(String courseTitle);

	Student getByMobildNumber(String mobileNumber) throws NotFoundException;

	Student getById(long id) throws NotFoundException;

	void removeById(long id) throws NotFoundException;

	Student add(Student student) throws InvalidDetailsException;

	Student modify(Student student) throws NotFoundException;

}
