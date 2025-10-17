package com.cts.springdemo;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.hamcrest.Matchers;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.MockMvc;

import com.cts.springdemo.entities.Course;
import com.cts.springdemo.repos.CourseRepo;

@ExtendWith(SpringExtension.class)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT, classes = SpringDemo03RestApiApplication.class)
@AutoConfigureMockMvc
@ActiveProfiles("test")
public class CourseControllerIntegrationTest {

	@Autowired
	private MockMvc mvc;

	@Autowired
	private CourseRepo courseRepo;

	Course testData;

	@BeforeEach
	void insertTestData() {
		testData = courseRepo.save(new Course(null, "TestCourse", 0.0));
		courseRepo.flush();
	}

	@AfterEach
	void clearTestData() {
		courseRepo.deleteAll();
		courseRepo.flush();
		testData = null;
	}

	@Test
	void getAll_test() throws Exception {
		mvc.perform(get("/courses").contentType(MediaType.APPLICATION_JSON)).andExpect(status().isOk())
		.andExpect(jsonPath("$", Matchers.hasSize(1)));
	}

	@Test
	void getById_test_givenAnExistingId() throws Exception {
		mvc.perform(get("/courses/"+testData.getCourseId()).contentType(MediaType.APPLICATION_JSON)).andExpect(status().isOk())		
		.andExpect(jsonPath("$.title", Matchers.equalTo(testData.getTitle())))
		.andExpect(jsonPath("$.fee", Matchers.equalTo(testData.getFee())));
	}
	
	@Test
	void getById_test_givenAnNonExistingId() throws Exception {
		mvc.perform(get("/courses/0").contentType(MediaType.APPLICATION_JSON)).andExpect(status().isNotFound());
	}
}
