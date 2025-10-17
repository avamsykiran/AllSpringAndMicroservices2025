package com.cts.springdemo.service;

import java.time.LocalTime;

import org.springframework.stereotype.Service;

@Service
public class GreetingServiceTimeBasedImpl implements GreetingService {

	@Override
	public String greetUser(String userName) {
		String greeting="";
		
		int h = LocalTime.now().getHour();
		
		if(h<=11 && h>=3) greeting= "Good Morning";
		else if(h<=15 && h>11) greeting= "Good After Noon";
		else greeting="Good Evening";
		
		return greeting + " " + userName;
	}

}
