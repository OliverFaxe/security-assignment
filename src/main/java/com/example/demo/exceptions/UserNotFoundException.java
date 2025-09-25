package com.example.demo.exceptions;

public class UserNotFoundException extends RuntimeException {
    public UserNotFoundException() {
        super("The user could not be found.");
    }
}

