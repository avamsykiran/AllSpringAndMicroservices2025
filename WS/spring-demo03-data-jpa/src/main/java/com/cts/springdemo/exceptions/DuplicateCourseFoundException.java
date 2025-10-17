package com.cts.springdemo.exceptions;

public class DuplicateCourseFoundException extends Exception {

	private static final long serialVersionUID = 1L;

	public DuplicateCourseFoundException() {
		super();
	}

	public DuplicateCourseFoundException(String message, Throwable cause, boolean enableSuppression,
			boolean writableStackTrace) {
		super(message, cause, enableSuppression, writableStackTrace);
	}

	public DuplicateCourseFoundException(String message, Throwable cause) {
		super(message, cause);
	}

	public DuplicateCourseFoundException(String message) {
		super(message);
	}

	public DuplicateCourseFoundException(Throwable cause) {
		super(cause);	
	}

	
}
