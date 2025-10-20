package org.example.kata_boot_api.exceptions;

public class UserNotFoundException extends RuntimeException {
    public UserNotFoundException(int id) {
        super("User not found with id = " + id);
    }
}
