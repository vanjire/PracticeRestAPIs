package com.example.PracticeRestAPIs;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.example.PracticeRestAPIs.Exceptions.ResourceNotFoundException;



@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<String> handleResourceNotFound(
            ResourceNotFoundException e) {

        return ResponseEntity
                
                .status(HttpStatus.NOT_FOUND)
        .body(e.getMessage());
    }
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ResponseErrors> handleValidation(
            MethodArgumentNotValidException ex) {

        Map<String,String> errors = new HashMap<>();

        ex.getBindingResult()
          .getFieldErrors()
          .forEach(error ->
              errors.put(
                  error.getField(),
                  error.getDefaultMessage()));
        ResponseErrors response=new ResponseErrors(
        		 LocalDateTime.now(),
                 400,
                 "Validation failed",
                 errors
        		);
        return ResponseEntity
        .status(HttpStatus.BAD_REQUEST)
        .body(response);
    }
}
