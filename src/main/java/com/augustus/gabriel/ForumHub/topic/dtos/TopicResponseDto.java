package com.augustus.gabriel.ForumHub.topic.dtos;

import java.time.LocalDateTime;

public record TopicResponseDto(

    String title,

    String content,

    LocalDateTime createdAt,

    String status,

    String authorUsername,

    String categoryName
) {}
