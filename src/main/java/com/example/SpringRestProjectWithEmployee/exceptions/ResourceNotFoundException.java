package com.example.SpringRestProjectWithEmployee.exceptions;

import java.io.Serializable;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

//IMPORTANT CLASS => for final assessment

@ResponseStatus(HttpStatus.NOT_FOUND)
public class ResourceNotFoundException extends Exception{
	
	private static final long serialVersionUID=1L;

	public ResourceNotFoundException(String message) {
		super(message);
	}
	

}
