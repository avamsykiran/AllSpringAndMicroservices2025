package com.cts.springdemo.api;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.cts.springdemo.entities.Course;
import com.cts.springdemo.entities.Gender;
import com.cts.springdemo.entities.Student;
import com.cts.springdemo.exceptions.InvalidDetailsException;
import com.cts.springdemo.exceptions.NotFoundException;
import com.cts.springdemo.services.StudentService;
import com.cts.springdemo.util.ExcpetionsUtility;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/students")
public class StudentController {

	@Autowired
	private StudentService studentService;

	@GetMapping
	public ResponseEntity<List<Student>> getAll(@RequestParam Optional<String> courseTitle,@RequestParam Optional<Gender> gender) {
		ResponseEntity<List<Student>> result = null;
		
		System.out.println(courseTitle);
		
		if(courseTitle.isPresent()) {
			result = ResponseEntity.ok(studentService.getAllByCourseTitle(courseTitle.get()));
		}else if(gender.isPresent()) {
			result = ResponseEntity.ok(studentService.getAllByGender(gender.get()));
		}else {
			result = ResponseEntity.ok(studentService.getAll());
		}
		return result;
	}

	@GetMapping("/{sid:[1-9][0-9]{0,3}}")
	public ResponseEntity<Student> getById(@PathVariable("sid") long sid) throws NotFoundException {
		return ResponseEntity.ok(studentService.getById(sid));
	}

	@GetMapping("/{mno:[1-9][0-9]{9}}")
	public ResponseEntity<Student> getByMobile(@PathVariable("mno") String mobileNumber) throws NotFoundException {
		return ResponseEntity.ok(studentService.getByMobildNumber(mobileNumber));
	}

	@PostMapping
	public ResponseEntity<Student> addStudent(@RequestBody @Valid Student student, BindingResult bindingResult)
			throws InvalidDetailsException {

		if (bindingResult.hasErrors()) {
			throw new InvalidDetailsException(ExcpetionsUtility.of(bindingResult));
		}
		
		return new ResponseEntity<>(studentService.add(student), HttpStatus.CREATED);
	}

	@PutMapping("/{sid}")
	public ResponseEntity<Student> updateStudent(@PathVariable("sid") long sid, @RequestBody @Valid Student student,
			BindingResult bindingResult) throws InvalidDetailsException, NotFoundException {

		if (sid != student.getStudentId()) {
			throw new InvalidDetailsException("The intenteded record and the actual record are not he same");
		}

		if (bindingResult.hasErrors()) {
			throw new InvalidDetailsException(ExcpetionsUtility.of(bindingResult));
		}

		return new ResponseEntity<>(studentService.modify(student), HttpStatus.ACCEPTED);
	}
	
	@DeleteMapping("/{sid}")
	public ResponseEntity<Void> deleteById(@PathVariable("sid") long sid) throws NotFoundException {
		studentService.removeById(sid);
		return new ResponseEntity<>(HttpStatus.NO_CONTENT);
	}
	
}
