package com.example.SpringRestProjectWithEmployee.exceptions;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

@RestControllerAdvice
public class HandleBadRequestException {
	
	@ResponseStatus(HttpStatus.BAD_REQUEST)   //400 for bad request
	@ExceptionHandler(BadRequestException.class)
	public ErrorConfig handleBadRequestException(Exception ex,WebRequest wR) 
	{
		ErrorConfig errorData=new ErrorConfig(LocalDateTime.now(),ex.getMessage(),wR.getDescription(false),"BAD REQUEST");
		
		return errorData;
	}

}
