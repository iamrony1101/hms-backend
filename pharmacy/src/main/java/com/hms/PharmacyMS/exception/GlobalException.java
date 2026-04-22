package com.hms.PharmacyMS.exception;

import com.hms.PharmacyMS.dto.ErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalException {

    @ExceptionHandler(HmsException.class)
    public ResponseEntity<ErrorResponse> handleException(HmsException ex){

        ErrorResponse error = new ErrorResponse();
        error.setErrorMessage(ex.getMessage());
        error.setErrorCode(HttpStatus.CONFLICT.value());
        error.setTimeStamp(LocalDateTime.now());

        return new ResponseEntity<>(error,HttpStatus.CONFLICT);
    }
}
