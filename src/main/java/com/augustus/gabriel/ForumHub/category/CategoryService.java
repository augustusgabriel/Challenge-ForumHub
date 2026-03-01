package com.augustus.gabriel.ForumHub.category;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import com.augustus.gabriel.ForumHub.category.dtos.CategoryCreationDto;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CategoryService {
    
    private final CategoryRepository repository;

    public void create(CategoryCreationDto dto){
        try {

            Category category = Category.builder()
                .name(dto.name().toUpperCase())
                .build();

            repository.save(category);
        } catch (DataIntegrityViolationException e) {
            throw new DataIntegrityViolationException("This category already exists.");
        }
    }

    public Category findByName(String name){
        
        return repository.findByNameIgnoringCase(name).orElseThrow(
            () -> new RuntimeException("Category not found.")
        );
    }
}
