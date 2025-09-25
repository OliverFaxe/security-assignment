package com.example.demo.exceptions;

public class ListNotFoundException extends RuntimeException {
    public ListNotFoundException() {
        super("The requested list could not be found.");
    }
}
