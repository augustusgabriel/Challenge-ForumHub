package com.augustus.gabriel.ForumHub.user;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import com.augustus.gabriel.ForumHub.user.dtos.UserCreationDto;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {
    
    private final UserRepository repository;
    private final UserMapper mapper;

    public void create(UserCreationDto dto){

        try {
            
            User user = mapper.fromDto(dto);

            repository.save(user);
        } catch (DataIntegrityViolationException e) {
            throw new DataIntegrityViolationException("Username or email already in use.");
        }
    }

    public User findByUsername(String username){

        return repository.findByUsername(username).orElseThrow(
            () -> new RuntimeException("User not found.")
        );
    }
}
