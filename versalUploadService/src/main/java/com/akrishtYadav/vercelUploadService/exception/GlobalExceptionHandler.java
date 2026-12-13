package com.akrishtYadav.vercelUploadService.exception;

import org.eclipse.jgit.lib.Repository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(RepositoryCloneException.class)
    public ResponseEntity<Map<String,String>> handleCloneException(RepositoryCloneException exception) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("Error: ",exception.getMessage()));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String,String>> handleAnyException(Exception exception) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of("Error: ",exception.getMessage()));
    }

}
