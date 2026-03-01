package com.augustus.gabriel.ForumHub.topic;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import com.augustus.gabriel.ForumHub.category.Category;
import com.augustus.gabriel.ForumHub.category.CategoryService;
import com.augustus.gabriel.ForumHub.topic.dtos.TopicCreationDto;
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
            throw new DataIntegrityViolationException("Already exists a topic about this subject.");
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
}
