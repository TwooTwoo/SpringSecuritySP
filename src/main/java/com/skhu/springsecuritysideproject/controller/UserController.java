package com.skhu.springsecuritysideproject.controller;

import com.skhu.springsecuritysideproject.dto.UserRequest;
import com.skhu.springsecuritysideproject.dto.UserResponse;
import com.skhu.springsecuritysideproject.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;
/*
    @GetMapping
    public ResponseEntity<UserResponse> createUser(@RequestBody UserRequest request) {

    }*/

}
