package com.cts.springdemo;

import java.util.Scanner;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class SpringDemo03DataJpaApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringDemo03DataJpaApplication.class, args);
	}

	@Bean
	Scanner kbin() {
		return new Scanner(System.in);
	}
}
