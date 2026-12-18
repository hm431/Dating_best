package com.coolguys.order_manager.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class OrderAlreadyExistsException extends RuntimeException {

    public OrderAlreadyExistsException(final Long eventId) {
        super("Order already exists with event id: " + eventId);
    }
}
