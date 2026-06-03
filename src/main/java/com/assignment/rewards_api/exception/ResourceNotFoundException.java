package com.assignment.rewards_api.exception;
public class ResourceNotFoundException
       extends RuntimeException {

    public ResourceNotFoundException(String message) {
        super(message);
    }
}