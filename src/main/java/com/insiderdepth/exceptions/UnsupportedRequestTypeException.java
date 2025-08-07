package com.insiderdepth.exceptions;

public class UnsupportedRequestTypeException extends RuntimeException {
    public UnsupportedRequestTypeException(String message) {
        super(message);
    }
    public UnsupportedRequestTypeException(String message, Throwable cause){
        super(message, cause);
    }
}
