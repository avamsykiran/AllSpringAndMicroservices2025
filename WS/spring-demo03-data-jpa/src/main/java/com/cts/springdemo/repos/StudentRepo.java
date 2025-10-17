package com.cts.springdemo.repos;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.cts.springdemo.entities.Gender;
import com.cts.springdemo.entities.Student;

public interface StudentRepo extends JpaRepository<Student, Long> {

	List<Student> findAllByGender(Gender gender);
	Optional<Student> findByContactMobileNumber(String mobileNumber);
	
	@Query("SELECT s FROM Student s JOIN s.course c WHERE c.title=:title")
	List<Student> findAllByCourseTitle(String title);	
}
