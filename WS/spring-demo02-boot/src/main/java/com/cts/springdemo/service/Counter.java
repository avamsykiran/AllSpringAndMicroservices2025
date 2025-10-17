package com.cts.springdemo.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Service;

@Service
@Scope("prototype")
public class Counter {

	@Value("${counter.seed}")
	private int seed;
	
	public int next() {
		return (++seed);
	}
}
