package com.augustus.gabriel.ForumHub.topic.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record TopicCreationDto(

    @NotBlank
    @Size(max = 30)
    String title,

    @NotBlank
    String content,

    @NotBlank
    @Size(max = 30)
    String authorUsername,

    @NotBlank
    @Size(max = 50)
    String categoryName
) {}
