package com.cts.springdemo.repos;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cts.springdemo.entities.Course;

public interface CourseRepo extends JpaRepository<Course, Long> {

}
