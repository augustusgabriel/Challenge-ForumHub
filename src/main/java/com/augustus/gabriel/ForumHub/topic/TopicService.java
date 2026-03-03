package com.augustus.gabriel.ForumHub.topic;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.augustus.gabriel.ForumHub.category.Category;
import com.augustus.gabriel.ForumHub.category.CategoryService;
import com.augustus.gabriel.ForumHub.topic.dtos.TopicCreationDto;
import com.augustus.gabriel.ForumHub.topic.dtos.TopicResponseDto;
import com.augustus.gabriel.ForumHub.topic.dtos.TopicUpdateDto;
import com.augustus.gabriel.ForumHub.user.User;
import com.augustus.gabriel.ForumHub.user.UserService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TopicService {
    
    private final TopicRepository repository;
    private final UserService userService;
    private final CategoryService categoryService;
    
    @Transactional
    public Topic create(TopicCreationDto topicDto){
        
        boolean exists = repository.existsByTitleIgnoreCaseAndContentIgnoreCase(
            topicDto.title(), topicDto.content()
        );
            
        if (exists){
            throw new DataIntegrityViolationException("BUSINESS: A topic with the same title and content already exists");
        }

        User user = userService.findByUsername(topicDto.authorUsername());
        Category category = categoryService.findByName(topicDto.categoryName());

        Topic topic = Topic.builder()
            .title(topicDto.title())
            .content(topicDto.content())
            .author(user)
            .category(category)
            .build();
        
        repository.save(topic);

        return topic;
    }

    public Page<TopicResponseDto> findAll(Pageable pageable){

        Page<Topic> topicsPage = repository.findAllWithAuthorAndCategoryOrdered(pageable);

        return topicsPage.map(
            topic -> new TopicResponseDto(topic.getTitle(),
            topic.getContent(),
            topic.getCreatedAt(),
            topic.getStatus().name(),
            topic.getAuthor().getUsername(),
            topic.getCategory().getName())
        );
    }

    public TopicResponseDto findById(Long id){

        Topic topic = repository.findById(id).orElseThrow(
            () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Topic not found.")
        );

        return new TopicResponseDto(
          topic.getTitle(),
          topic.getContent(),
          topic.getCreatedAt(),
          topic.getStatus().name(),
          topic.getAuthor().getUsername(),
          topic.getCategory().getName()  
        );
    }

    @Transactional
    public void update(Long id, TopicUpdateDto updateDto){

        Topic topic = repository.findById(id).orElseThrow(
            () -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Topic not found."
            )
        );

        Category category = categoryService.findByName(updateDto.categoryName());

        boolean alreadyExists = repository.isDuplicateOf(
            updateDto.title(), updateDto.content(), id
        );
        
        if (alreadyExists){
            throw new RuntimeException("BUSINESS: A topic with the same title and content already exists");
        }

        topic.updateDetails(
            updateDto.title(), updateDto.content(), category
        );
    }

    @Transactional
    public void delete(Long id){

        Topic topic = repository.findById(id).orElseThrow(
            () -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Topic not found."
            )
        );

        repository.delete(topic);
    }
}
