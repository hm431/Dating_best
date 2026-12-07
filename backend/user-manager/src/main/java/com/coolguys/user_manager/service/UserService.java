package com.coolguys.user_manager.service;

import com.coolguys.user_manager.model.dto.UserCreation;
import com.coolguys.user_manager.model.dto.UserModification;
import com.coolguys.user_manager.model.entity.UserEntity;

public interface UserService {
    UserEntity createUser(UserCreation userCreation);
    UserEntity getUserById(Long id);
    UserEntity updateUser(Long id, UserModification userModification);
    void deleteUser(Long id);
}
