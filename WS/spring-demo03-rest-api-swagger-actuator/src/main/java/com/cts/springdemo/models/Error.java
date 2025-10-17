package com.cts.springdemo.models;

import java.util.Objects;

public class Error {

	private int errorCode;
	private String message;

	public Error(int errorCode, String message) {
		super();
		this.errorCode = errorCode;
		this.message = message;
	}

	public int getErrorCode() {
		return errorCode;
	}

	public void setErrorCode(int errorCode) {
		this.errorCode = errorCode;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	@Override
	public int hashCode() {
		return Objects.hash(errorCode, message);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Error other = (Error) obj;
		return errorCode == other.errorCode && Objects.equals(message, other.message);
	}

	@Override
	public String toString() {
		return "Error [errorCode=" + errorCode + ", message=" + message + "]";
	}

}
