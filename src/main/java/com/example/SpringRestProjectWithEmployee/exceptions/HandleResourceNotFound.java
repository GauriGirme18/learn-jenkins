package com.example.SpringRestProjectWithEmployee.exceptions;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

@RestControllerAdvice
public class HandleResourceNotFound 
{
	@ExceptionHandler(ResourceNotFoundException.class)
	@ResponseStatus(HttpStatus.NOT_FOUND)
	public ErrorConfig handleResourceNotFound(Exception ex,WebRequest wR) 
	{
		ErrorConfig errorData=new ErrorConfig(LocalDateTime.now(),ex.getMessage(),wR.getDescription(false),"EMPLOYEE NOT FOUND");
		
		return errorData;
	}

}
