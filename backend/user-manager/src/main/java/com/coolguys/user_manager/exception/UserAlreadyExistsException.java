package com.coolguys.user_manager.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class UserAlreadyExistsException extends RuntimeException {
    
    public UserAlreadyExistsException(final String email) {
        super("User already exists with email: " + email);
    }
    
}