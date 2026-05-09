package com.llyods.payments.producer;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import lombok.AllArgsConstructor;
import lombok.Getter;

@ControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(AccountException.class)
    public ResponseEntity<String> handleAccountException(AccountException ex) {
        return new ResponseEntity<>(ex.getMessage(), ex.getStatus());
    }
}

@Getter
@AllArgsConstructor
class AccountException extends RuntimeException {
    private HttpStatus status;
    private String message;
	public HttpStatus getStatus() {
		return status;
	}
	@Override
	public String getMessage() {
		return message;
	}
    
    
}
