package com.cts.springdemo.api;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.cts.springdemo.exceptions.NotFoundException;
import com.cts.springdemo.exceptions.InvalidDetailsException;
import com.cts.springdemo.models.Error;

@RestControllerAdvice
public class ExceptionsAdvice {
		
	private Logger logger;
	
	public ExceptionsAdvice() {
		logger = LoggerFactory.getLogger(this.getClass());
	}

	@ExceptionHandler(NotFoundException.class)
	public ResponseEntity<Error> handleCourseNotFoundException(NotFoundException exp){
		logger.error(exp.getMessage(), exp);
		return new ResponseEntity<>(new Error(101,exp.getMessage()),HttpStatus.NOT_FOUND);
	}
	
	@ExceptionHandler(InvalidDetailsException.class)
	public ResponseEntity<Error> handleInvalidCourseDetailsException(InvalidDetailsException exp){
		logger.error(exp.getMessage(), exp);
		return new ResponseEntity<>(new Error(102,exp.getMessage()),HttpStatus.BAD_REQUEST);
	}
	
	@ExceptionHandler(Exception.class)
	public ResponseEntity<Error> handleAnyUnhandledException(Exception exp){
		logger.error(exp.getMessage(), exp);
		return new ResponseEntity<>(new Error(103,exp.getMessage()),HttpStatus.INTERNAL_SERVER_ERROR);
	}
}
