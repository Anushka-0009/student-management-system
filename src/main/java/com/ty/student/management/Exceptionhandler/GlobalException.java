package com.ty.student.management.Exceptionhandler;

import com.ty.student.management.response.ResponseHandler;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;


    @ControllerAdvice
    public class GlobalException {

        @ExceptionHandler(value = UserNotFound.class)
        @ResponseStatus(HttpStatus.NOT_FOUND)
        public ResponseEntity<?> handleUserNotFound(UserNotFound e) {
            return ResponseHandler.generate(null,e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }


