package com.example.demo.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record SignUpDto(
        @NotBlank String name,
        @NotBlank String email,
        @NotBlank @Pattern(regexp = "^[0-9]{6,}$", message = "Invalid password") String password,
        @NotBlank String rePassword,
        @NotBlank String phone) {

}
