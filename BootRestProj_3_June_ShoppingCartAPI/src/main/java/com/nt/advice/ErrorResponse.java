package com.nt.advice;

import java.time.LocalDateTime;

public class ErrorResponse {
	private  String errorCode;
	private  String message;
	private LocalDateTime timeStamp;
	private String path;
	
	
	public ErrorResponse() {}
	
	public ErrorResponse(String errorCode, String message, LocalDateTime timeStamp, String path) {
		super();
		this.errorCode = errorCode;
		this.message = message;
		this.timeStamp = timeStamp;
		this.path = path;
	}

	public String getErrorCode() {
		return errorCode;
	}

	public void setErrorCode(String errorCode) {
		this.errorCode = errorCode;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public LocalDateTime getTimeStamp() {
		return timeStamp;
	}

	public void setTimeStamp(LocalDateTime timeStamp) {
		this.timeStamp = timeStamp;
	}

	public String getPath() {
		return path;
	}

	public void setPath(String path) {
		this.path = path;
	}
	
	
}
