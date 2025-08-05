package com.example.demo.dtos;

public record SignUpResponse(String message, UserSignUpResponse user, String token) {

    public record UserSignUpResponse(String name, String email, String role) {}
}



