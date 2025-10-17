package com.cts.springdemo.exceptions;

public class InvalidDetailsException extends Exception {

	private static final long serialVersionUID = 1L;

	public InvalidDetailsException() {
		super();
	}

	public InvalidDetailsException(String message, Throwable cause, boolean enableSuppression,
			boolean writableStackTrace) {
		super(message, cause, enableSuppression, writableStackTrace);
	}

	public InvalidDetailsException(String message, Throwable cause) {
		super(message, cause);
	}

	public InvalidDetailsException(String message) {
		super(message);
	}

	public InvalidDetailsException(Throwable cause) {
		super(cause);	
	}

	
}
