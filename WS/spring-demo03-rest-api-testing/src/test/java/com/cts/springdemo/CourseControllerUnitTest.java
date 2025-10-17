package com.cts.springdemo;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.Arrays;
import java.util.List;

import org.hamcrest.Matchers;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.MockMvc;

import com.cts.springdemo.api.CourseController;
import com.cts.springdemo.entities.Course;
import com.cts.springdemo.services.CourseService;
import com.cts.springdemo.services.StudentService;

@ExtendWith(SpringExtension.class)
@WebMvcTest(CourseController.class)
public class CourseControllerUnitTest {

	@Autowired
	private MockMvc mvc;

	@MockitoBean
	private CourseService courseService;

	@MockitoBean
	private StudentService studentService;

	@Test
	void getAll_test() throws Exception {
		List<Course> crs = Arrays.asList(new Course(101L, "SomeCourse", 0.0));

		Mockito.when(courseService.getAll()).thenReturn(crs);

		mvc.perform(get("/courses").contentType(MediaType.APPLICATION_JSON)).andExpect(status().isOk())
				.andExpect(jsonPath("$", Matchers.hasSize(1)));
	}
}
