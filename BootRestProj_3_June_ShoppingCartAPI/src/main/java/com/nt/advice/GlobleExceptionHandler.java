package com.nt.advice;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.nt.exception.CartItemNotFoundException;

@RestControllerAdvice
public class GlobleExceptionHandler {

	@ExceptionHandler(CartItemNotFoundException.class)
	public String exp1(CartItemNotFoundException exp) {
		return exp.getMessage();
	}

	@ExceptionHandler(Exception.class)
	public String exp2(Exception exp) {
		return exp.getMessage();
	}
}