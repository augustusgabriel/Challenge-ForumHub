package com.augustus.gabriel.ForumHub.category.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CategoryCreationDto(

    @NotBlank
    @Size(max = 50)
    String name
) {}
