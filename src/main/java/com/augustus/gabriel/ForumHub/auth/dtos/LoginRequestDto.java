package com.augustus.gabriel.ForumHub.auth.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record LoginRequestDto(

    @NotBlank
    @Size(max = 30)
    String username,

    @NotBlank
    @Size(min = 8)
    String password
) {}
