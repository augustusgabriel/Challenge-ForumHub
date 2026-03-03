package com.augustus.gabriel.ForumHub.topic.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record TopicUpdateDto(

    @NotBlank(message = "Topic title is mandatory.")
    @Size(max = 30)
    String title,

    @NotBlank(message = "Topic content is mandatory.")
    String content,

    @NotBlank(message = "Topic category is mandatory.")
    @Size(max = 50)
    String categoryName
) {}
