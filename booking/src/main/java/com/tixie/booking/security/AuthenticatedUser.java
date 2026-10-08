package com.tixie.booking.security;

public class AuthenticatedUser {
    private final int id;
    private final String email;

    public AuthenticatedUser(int id, String email) {
        this.id = id;
        this.email = email;
    }

    public int getId() { return id; }
    public String getEmail() { return email; }
}