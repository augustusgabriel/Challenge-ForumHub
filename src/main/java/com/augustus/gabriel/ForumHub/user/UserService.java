package com.augustus.gabriel.ForumHub.user;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.augustus.gabriel.ForumHub.auth.dtos.RegisterRequestDto;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {
    
    private final UserRepository repository;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public void create(RegisterRequestDto dto){

        try {
            
            User user = User.builder()
                .username(dto.username())
                .email(dto.email())
                .password(passwordEncoder.encode(dto.password()))
                .build();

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
