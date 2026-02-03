package com.example.ZipImport.exception;

public class ImportException extends RuntimeException {
    public ImportException(String msg, Throwable cause) {
        super(msg, cause);
    }
}