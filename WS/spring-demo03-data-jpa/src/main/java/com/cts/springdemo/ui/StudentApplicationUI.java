package com.cts.springdemo.ui;

import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.cts.springdemo.entities.Course;
import com.cts.springdemo.exceptions.CourseNotFoundException;
import com.cts.springdemo.exceptions.DuplicateCourseFoundException;
import com.cts.springdemo.services.CourseService;

@Component
public class StudentApplicationUI implements CommandLineRunner {

	@Autowired
	private Scanner kbin;
	
	@Autowired
	private CourseService courseService;
	
	@Override
	public void run(String... args) throws Exception {
		boolean shallContinu = true;
		
		while(shallContinu) {
			System.out.println("Coures - Command(ADD/DELETE/LIST/QUIT): ");
			String command = kbin.next().toUpperCase();
			
			switch(command) {
			case "ADD": doAdd(); break;
			case "DELETE": doDelete(); break;
			case "LIST": doList(); break;
			case "QUIT": shallContinu=false; break;
			default: System.out.println("UnKnown Command");
			}
		}
		
		System.out.println("App Terminated");		
	}

	private void doAdd() {
		Course course = new Course();
		System.out.println("Title: ");
		course.setTitle(kbin.next());
		System.out.println("Fee: ");
		course.setFee(kbin.nextDouble());
		try {
			courseService.add(course);
			System.out.println("Course Added");
		} catch (DuplicateCourseFoundException e) {
			System.out.println(e.getMessage());
		}
	}

	private void doDelete() {
		System.out.println("Course Id: ");
		long cid = kbin.nextLong();
		try {
			courseService.removeById(cid);
			System.out.println("Course Deleted");
		} catch (CourseNotFoundException e) {
			System.out.println(e.getMessage());
		}
	}

	private void doList() {
		courseService.getAll().stream().forEach(System.out::println);
	}

}
