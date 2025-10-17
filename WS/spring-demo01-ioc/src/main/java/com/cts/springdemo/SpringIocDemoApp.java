package com.cts.springdemo;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.cts.springdemo.ui.WelcomeUI;
@SuppressWarnings("resource")
public class SpringIocDemoApp {

	public static void main(String[] args) {		
		ApplicationContext container = new AnnotationConfigApplicationContext(SpringIoCDemoConfig.class);
		WelcomeUI welcomeUIObj = (WelcomeUI) container.getBean("welcomeUI");
		welcomeUIObj.run();
	}

}
