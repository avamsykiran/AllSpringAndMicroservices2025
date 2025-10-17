package com.cts.springdemo.ui;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class SampleUI implements CommandLineRunner {

	@Value("${spring.application.name}")
	private String appTitle;

	@Override
	public void run(String... args) throws Exception {
		System.out.println(appTitle);
	}
	
	
}
