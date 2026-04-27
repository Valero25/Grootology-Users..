package com.example.domain.valueobjects;

import com.example.domain.exceptions.DomainException;

public record Email(String value) {
    public Email {
        if (value == null || !value.matches("^[\\w.+-]+@[\\w.-]+\\.[a-zA-Z]{2,}$")) {
            throw new DomainException("Invalid email address: " + value);
        }
    }
}
