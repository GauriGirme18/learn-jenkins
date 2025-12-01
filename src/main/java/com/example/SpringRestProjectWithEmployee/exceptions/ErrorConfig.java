package com.example.SpringRestProjectWithEmployee.exceptions;

import java.time.LocalDateTime;

//ErrorConfig,HandleResourceNotFound,resourceNotFound=> this three classes are basically created if the employee not found
//they can also asked to give validation if email is not found

public class ErrorConfig {
	private LocalDateTime localDateTime;
	private String message;
	private String path;
	private String errorCode;
	public LocalDateTime getLocalDateTime() {
		return localDateTime;
	}
	public void setLocalDateTime(LocalDateTime localDateTime) {
		this.localDateTime = localDateTime;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public String getPath() {
		return path;
	}
	public void setPath(String path) {
		this.path = path;
	}
	public String getErrorCode() {
		return errorCode;
	}
	public void setErrorCode(String errorCode) {
		this.errorCode = errorCode;
	}
	public ErrorConfig(LocalDateTime localDateTime, String message, String path, String errorCode) {
		super();
		this.localDateTime = localDateTime;
		this.message = message;
		this.path = path;
		this.errorCode = errorCode;
	}
	public ErrorConfig() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	

}
