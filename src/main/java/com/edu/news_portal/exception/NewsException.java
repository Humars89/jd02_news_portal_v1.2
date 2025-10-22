package com.edu.news_portal.exception;

public class NewsException extends RuntimeException {
    public NewsException(String message) {
        super(message);
    }

    public NewsException(String message, Throwable cause) {
        super(message, cause);
    }
}
