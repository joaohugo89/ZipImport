package com.example.ZipImport.exception;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ImportException.class)
    public ResponseEntity<?> handleImport(ImportException ex) {
        return ResponseEntity
            .badRequest()
            .body(Map.of(
                "error", ex.getMessage()
            ));
    }
}

