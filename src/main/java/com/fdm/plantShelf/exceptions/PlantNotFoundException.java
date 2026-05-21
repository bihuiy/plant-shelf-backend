package com.fdm.plantShelf.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class PlantNotFoundException extends RuntimeException{

    public PlantNotFoundException() {
        super();
    }

    public PlantNotFoundException(Long id) {
        super("Plant "+ id +" doesn't exist");
    }

    public PlantNotFoundException(String message) {
        super(message);
    }

    public PlantNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }

    public PlantNotFoundException(Throwable cause) {
        super(cause);
    }

    public PlantNotFoundException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
