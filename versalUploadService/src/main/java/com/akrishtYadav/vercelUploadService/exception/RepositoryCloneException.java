package com.akrishtYadav.vercelUploadService.exception;


public class RepositoryCloneException extends RuntimeException {
    public RepositoryCloneException(String message, Exception e) {
        super(message, e);
    }
}
