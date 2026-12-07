package com.coolguys.user_manager.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.coolguys.user_manager.model.dto.UserCreation;
import com.coolguys.user_manager.model.dto.UserModification;
import com.coolguys.user_manager.model.entity.UserEntity;
import com.coolguys.user_manager.service.UserService;
import com.coolguys.user_manager.utility.PathsUtility;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequiredArgsConstructor
@RequestMapping(path = PathsUtility.USERS_PATH)
public class UserController {

    private final UserService userService;

    @GetMapping("{id}")
    public UserEntity getUserById(@PathVariable final Long id) {
        return userService.getUserById(id);
    }
    
    
    @PostMapping(PathsUtility.SIGNUP_PATH)
    public UserEntity createUser(@Valid @RequestBody final UserCreation userCreation) {
        return userService.createUser(userCreation);
    }

    @PutMapping("{id}")
    public UserEntity updateUser(@PathVariable final Long id, @Valid @RequestBody final UserModification userModification) {
        return userService.updateUser(id, userModification);
    }

    @DeleteMapping("{id}")
    public void deleteUser(@PathVariable final Long id) {
        userService.deleteUser(id);
    }

} 
