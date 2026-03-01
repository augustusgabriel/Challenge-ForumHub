package com.augustus.gabriel.ForumHub.topic;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.augustus.gabriel.ForumHub.topic.dtos.TopicCreationDto;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/topics")
public class TopicController {
    
    private final TopicService service;

    public TopicController(TopicService service){
        this.service = service;
    }

    @PostMapping("")
    @ResponseStatus(HttpStatus.CREATED)
    public void createTopic(@RequestBody @Valid TopicCreationDto dto){

        service.create(dto);
    }
}
