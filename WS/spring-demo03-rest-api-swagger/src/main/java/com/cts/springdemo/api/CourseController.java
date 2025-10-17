package com.cts.springdemo.api;

import java.util.List;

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
import org.springframework.web.bind.annotation.RestController;

import com.cts.springdemo.entities.Course;
import com.cts.springdemo.entities.Student;
import com.cts.springdemo.exceptions.InvalidDetailsException;
import com.cts.springdemo.exceptions.NotFoundException;
import com.cts.springdemo.services.CourseService;
import com.cts.springdemo.services.StudentService;
import com.cts.springdemo.util.ExcpetionsUtility;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/courses")
public class CourseController {

	@Autowired
	private CourseService courseService;

	@Autowired
	private StudentService studentService;

	@GetMapping
	public ResponseEntity<List<Course>> getAll() {
		return ResponseEntity.ok(courseService.getAll());
	}

	@GetMapping("/{cid}")
	public ResponseEntity<Course> getById(@PathVariable("cid") long cid) throws NotFoundException {
		return ResponseEntity.ok(courseService.getById(cid));
	}
	
	@GetMapping("/{title}/students")
	public ResponseEntity<List<Student>> getAllStudentByCourseTitle(@PathVariable("title") String title) throws NotFoundException {
		return ResponseEntity.ok(studentService.getAllByCourseTitle(title));
	}

	@PostMapping
	public ResponseEntity<Course> addCourse(@RequestBody @Valid Course course, BindingResult bindingResult)
			throws InvalidDetailsException {

		if (bindingResult.hasErrors()) {
			throw new InvalidDetailsException(ExcpetionsUtility.of(bindingResult));
		}

		return new ResponseEntity<Course>(courseService.add(course), HttpStatus.CREATED);
	}

	@PutMapping("/{cid}")
	public ResponseEntity<Course> updateCourse(@PathVariable("cid") long cid, @RequestBody @Valid Course course,
			BindingResult bindingResult) throws InvalidDetailsException, NotFoundException {

		if (cid != course.getCourseId()) {
			throw new InvalidDetailsException("The intenteded record and the actual record are not he same");
		}

		if (bindingResult.hasErrors()) {
			throw new InvalidDetailsException(ExcpetionsUtility.of(bindingResult));
		}

		return new ResponseEntity<Course>(courseService.modify(course), HttpStatus.ACCEPTED);
	}
	
	@DeleteMapping("/{cid}")
	public ResponseEntity<Void> deleteById(@PathVariable("cid") long cid) throws NotFoundException {
		courseService.removeById(cid);
		return new ResponseEntity<>(HttpStatus.NO_CONTENT);
	}
	
}
