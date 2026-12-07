package com.coolguys.user_manager.mapper;

import org.springframework.stereotype.Component;

import com.coolguys.user_manager.model.dto.UserCreation;
import com.coolguys.user_manager.model.dto.UserModification;
import com.coolguys.user_manager.model.entity.UserEntity;

@Component
public class UserMapper {

    public UserEntity fromCreationToEntity(final UserCreation userCreation) {
        return UserEntity.builder()
            .userName(userCreation.userName())
            .email(userCreation.email())
            .tags(userCreation.tags())
            .build();
    }

    public UserEntity fromModificationToEntity(final UserModification userModification) {
        return UserEntity.builder()
            .userName(userModification.userName())
            .email(userModification.email())
            .tags(userModification.tags())
            .build();
    }

    public void applyModification(final UserModification userModification, final UserEntity userEntity) {
        if (userModification.userName() != null) {
            userEntity.setUserName(userModification.userName());
        }
        if (userModification.email() != null) {
            userEntity.setEmail(userModification.email());
        }
        if (userModification.tags() != null) {
            userEntity.setTags(userModification.tags());
        }
    }
    
}
