package com.augustus.gabriel.ForumHub.auth.dtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RegisterRequestDto(

    @NotBlank(message = "An username for the user is mandatory.")
    @Size(max = 30)
    String username,

    @NotBlank(message = "User email is mandatory.")
    @Email(message = "Please enter a valid email address.")
    String email,

    @NotBlank(message = "Password is mandatory.")
    @Size(min = 8, message = "Password must be at least 8 characters long.")
    String password
) {}
