package com.cts.springdemo.util;

import org.springframework.validation.BindingResult;
import org.springframework.validation.ObjectError;

public class ExcpetionsUtility {

	public static String of(BindingResult bindingResult) {
		return bindingResult.getAllErrors().stream().map(ObjectError::getDefaultMessage).reduce("",
				(m1, m2) -> m1 + "," + m2);
	}
}
