package com.example.SpringRestProjectWithEmployee.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
public class InternalServerException extends Exception{
	private static final long serialVersionUID=1L;

	public InternalServerException(String message) {
		super(message);
		// TODO Auto-generated constructor stub
	}

	

}
