package com.cts.springdemo;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import com.cts.springdemo.entities.Course;
import com.cts.springdemo.repos.CourseRepo;
import com.cts.springdemo.services.CourseServiceImpl;

@ExtendWith(SpringExtension.class)
public class CourseServiceImplUnitTest {

	@TestConfiguration
	static class CourseServiceImplUnitTestConfig {
				
		@Bean
		public CourseServiceImpl CourseServiceImpl() {
			return new CourseServiceImpl();
		}
	}
	
	@Autowired
	CourseServiceImpl courseServiceImpl;
	
	@MockitoBean
	private CourseRepo courseRepo;
	
	@Test
	public void getAll_test() throws Exception {
		List<Course> crs = Arrays.asList(
				new Course(101L, "SomeCourse", 0.0));
		
		Mockito.when(courseRepo.findAll()).thenReturn(crs);
		
		assertEquals(courseServiceImpl.getAll(), crs);		
	}
	
	
}
