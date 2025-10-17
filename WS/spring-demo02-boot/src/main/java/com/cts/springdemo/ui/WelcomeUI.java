package com.cts.springdemo.ui;

import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.cts.springdemo.service.Counter;
import com.cts.springdemo.service.GreetingService;

@Component
public class WelcomeUI implements CommandLineRunner {
	
	@Autowired
	@Qualifier("greetingServiceTimeBasedImpl")
	private GreetingService greetingService;

	@Autowired	
	private GreetingService greetingServiceSimpleImpl;
	
	@Autowired
	private Counter c1;

	@Autowired
	private Counter c2;
	
	@Autowired
	private Scanner scan;

	@Override
	public void run(String... args) throws Exception {
		System.out.println("Welcome All! This is my first spring app");
		
		System.out.println("User Name:? ");
		String userName = scan.nextLine();
		System.out.println(greetingService.greetUser(userName));
		System.out.println(greetingServiceSimpleImpl.greetUser(userName));
		
		System.out.println(c1.next());
		System.out.println(c1.next());
		System.out.println(c1.next());
		
		System.out.println(c2.next());
		System.out.println(c2.next());
		System.out.println(c2.next());
				
	}	
}
