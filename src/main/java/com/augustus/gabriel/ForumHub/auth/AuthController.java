package com.augustus.gabriel.ForumHub.auth;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.augustus.gabriel.ForumHub.auth.dtos.LoginRequestDto;
import com.augustus.gabriel.ForumHub.auth.dtos.RegisterRequestDto;
import com.augustus.gabriel.ForumHub.security.jwt.JwtService;
import com.augustus.gabriel.ForumHub.user.UserService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
    
    private final AuthenticationManager authManager;
    private final JwtService jwtService;
    private final UserService userService;

    @PostMapping("/register")
    public ResponseEntity<String> register(
        @RequestBody @Valid RegisterRequestDto registerDto
    ){
        userService.create(registerDto);

        return ResponseEntity.status(HttpStatus.CREATED).body("User registered successfully.");
    }

    @PostMapping("/login")
    public String login(@RequestBody @Valid LoginRequestDto loginDto){

        Authentication auth = authManager.authenticate(
            new UsernamePasswordAuthenticationToken(
                loginDto.username(), loginDto.password()
            )
        );

        return jwtService.generateToken((UserDetails) auth.getPrincipal());
    }
}