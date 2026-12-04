package com.example.helloworld.dto;

public record LoginResponse(
        String token,
        String tokenType,
        String username,
        long expiresIn
) {
}
