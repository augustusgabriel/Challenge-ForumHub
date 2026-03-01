package com.augustus.gabriel.ForumHub.user.dtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UserCreationDto(

    @NotBlank
    @Size(max = 30)
    String username,

    @Email
    @NotBlank
    String email,

    @NotBlank
    @Size(min = 8)
    String password
) {}
