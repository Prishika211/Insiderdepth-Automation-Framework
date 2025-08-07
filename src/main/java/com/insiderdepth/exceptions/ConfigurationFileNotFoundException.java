package com.insiderdepth.exceptions;

public class ConfigurationFileNotFoundException extends RuntimeException {
    public ConfigurationFileNotFoundException(String message) {
        super(message);
    }

    public ConfigurationFileNotFoundException(String message, Throwable cause){
        super(message, cause);
    }
}
