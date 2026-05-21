package com.fdm.plantShelf.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class ShelfNotFoundException extends RuntimeException {

    public ShelfNotFoundException() {
    }

    public ShelfNotFoundException(Long id) {
        super("Favorite plant "+ id +" doesn't exist");
    }

    public ShelfNotFoundException(String message) {
        super(message);
    }

    public ShelfNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }

    public ShelfNotFoundException(Throwable cause) {
        super(cause);
    }

    public ShelfNotFoundException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }

}
