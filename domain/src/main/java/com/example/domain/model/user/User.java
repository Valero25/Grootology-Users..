package com.example.domain.model.user;

import com.example.domain.valueobjects.Email;
import com.example.domain.valueobjects.UserId;

public class User {

    private final UserId id;
    private final String name;
    private final Email email;

    public User(UserId id, String name, Email email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    public UserId getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Email getEmail() {
        return email;
    }
}
