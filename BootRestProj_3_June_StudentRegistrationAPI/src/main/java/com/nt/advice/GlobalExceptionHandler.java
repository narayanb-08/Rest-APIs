package com.nt.advice;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.nt.exception.EmailNotFoundException;
import com.nt.exception.StudentNotFoundException;

import jakarta.servlet.http.HttpServletRequest;

@RestControllerAdvice
public class GlobalExceptionHandler 
{
	@ExceptionHandler(StudentNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleBaseException(
    		StudentNotFoundException  ex,
            HttpServletRequest request) {

        ErrorResponse response = new ErrorResponse();
        response.setErrorCode("404 Not Found");
        response.setMessage(ex.getMessage());
        response.setTimestamp(LocalDateTime.now());
        response.setPath(request.getRequestURI());

        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }
	
	
	@ExceptionHandler(EmailNotFoundException.class)
	public ResponseEntity<ErrorResponse>HadledEmailNotFoundException(EmailNotFoundException ex,HttpServletRequest req)
	{
		 ErrorResponse response = new ErrorResponse();
		 response.setErrorCode("404 Not Found");
		 response.setMessage(ex.getMessage());
		 response.setTimestamp(LocalDateTime.now());
		 response.setPath(req.getRequestURI());
		return new ResponseEntity<>(response,HttpStatus.BAD_REQUEST);
		
	}
}
