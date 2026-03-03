package com.augustus.gabriel.ForumHub.topic;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.augustus.gabriel.ForumHub.topic.dtos.TopicCreationDto;
import com.augustus.gabriel.ForumHub.topic.dtos.TopicResponseDto;
import com.augustus.gabriel.ForumHub.topic.dtos.TopicUpdateDto;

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

    @GetMapping("")
    public Page<TopicResponseDto> getAll(
        @PageableDefault(page = 0, size = 10)
        Pageable pageable
    ){

        return service.findAll(pageable);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TopicResponseDto> getTopic(@PathVariable Long id){

        return ResponseEntity.ok(service.findById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> updateTopic(
        @PathVariable Long id, @RequestBody @Valid TopicUpdateDto dto
    ){

        service.update(id, dto);

        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTopic(@PathVariable Long id){

        service.delete(id);

        return ResponseEntity.noContent().build();
    }
}
