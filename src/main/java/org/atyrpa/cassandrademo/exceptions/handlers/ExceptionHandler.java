package org.atyrpa.cassandrademo.exceptions.handlers;

import org.atyrpa.cassandrademo.domain.ErrorDto;
import org.atyrpa.cassandrademo.exceptions.UserAlreadyExistsException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;


@ControllerAdvice
public class ExceptionHandler {

    @org.springframework.web.bind.annotation.ExceptionHandler
    public ResponseEntity<ErrorDto> userAlreadyExistsException(UserAlreadyExistsException e) {
        ErrorDto errorDto = new ErrorDto(e.getMessage());
        return new ResponseEntity<>(errorDto, HttpStatus.CONFLICT);
    }
}
