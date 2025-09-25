package com.example.demo.exceptions;

public class TodoNotFoundException extends RuntimeException {
    public TodoNotFoundException() {
        super("The specific Todo could not be found");
    }
}
