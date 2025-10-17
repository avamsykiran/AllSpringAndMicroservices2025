package com.cts.springdemo.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cts.springdemo.entities.Gender;
import com.cts.springdemo.entities.Student;
import com.cts.springdemo.exceptions.InvalidDetailsException;
import com.cts.springdemo.exceptions.NotFoundException;
import com.cts.springdemo.repos.CourseRepo;
import com.cts.springdemo.repos.StudentRepo;

@Service
public class StudentServiceImpl implements StudentService {

	@Autowired
	private StudentRepo studentRepo;

	@Autowired
	private CourseRepo courseRepo;

	@Override
	public List<Student> getAll() {
		return studentRepo.findAll();
	}

	@Override
	public List<Student> getAllByGender(Gender gender) {
		return studentRepo.findAllByGender(gender);
	}

	@Override
	public Student getByMobildNumber(String mobileNumber) throws NotFoundException {
		Optional<Student> studentWrapper = studentRepo.findByContactMobileNumber(mobileNumber);

		if (!studentWrapper.isPresent()) {
			throw new NotFoundException("Record with the given criteria not found");
		}

		return studentWrapper.get();
	}

	@Override
	public List<Student> getAllByCourseTitle(String courseTitle) {
		return studentRepo.findAllByCourseTitle(courseTitle);
	}

	@Override
	public Student getById(long id) throws NotFoundException {
		Optional<Student> studentWrapper = studentRepo.findById(id);

		if (!studentWrapper.isPresent()) {
			throw new NotFoundException("Record with the given criteria not found");
		}

		return studentWrapper.get();
	}

	@Override
	public void removeById(long id) throws NotFoundException {
		if (!studentRepo.existsById(id)) {
			throw new NotFoundException("Record witht he given criteria not found");
		}
		studentRepo.deleteById(id);
	}

	@Override
	public Student add(Student student) throws InvalidDetailsException {
		
		if(student.getCourse()==null || student.getCourse().getCourseId()==null || !courseRepo.existsById(student.getCourse().getCourseId())) {
			throw new InvalidDetailsException("Student has to be linked to an existing course");
		}		
		
		return studentRepo.save(student);
	}

	@Override
	public Student modify(Student student) throws NotFoundException {
		
		if(!studentRepo.existsById(student.getStudentId())) {
			throw new NotFoundException("Record not found to update");			
		}
		
		return studentRepo.save(student);
	}

}
