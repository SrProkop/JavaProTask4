package org.example.model;

import lombok.Data;

@Data
public class User {
    private Long id;
    private String username;

    public User(Long id, String username) {
        this.username = username;
        this.id = id;
    }

    public User(String username) {
        this.username = username;
    }

    public User() {

    }
}
