package com.coolguys.user_manager.service.implementation;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;

import com.coolguys.user_manager.exception.UserAlreadyExistsException;
import com.coolguys.user_manager.exception.UserNotFoundException;
import com.coolguys.user_manager.mapper.UserMapper;
import com.coolguys.user_manager.model.dto.UserCreation;
import com.coolguys.user_manager.model.dto.UserModification;
import com.coolguys.user_manager.model.entity.UserEntity;
import com.coolguys.user_manager.repository.UserRepository;
import com.coolguys.user_manager.service.UserService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional(isolation = Isolation.READ_COMMITTED)
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    private final UserMapper userMapper;
    
    @Override
    public UserEntity getUserById(final Long id) {
        return userRepository.findById(id)
            .orElseThrow(() -> new UserNotFoundException(id));
    }

    @Override
    public UserEntity createUser(final UserCreation userCreation) {
        existsByEmail(userCreation.email());
        var userEntity = userMapper.fromCreationToEntity(userCreation);

        try {
            userEntity = userRepository.save(userEntity);
        } catch (final DataIntegrityViolationException e) {
            log.error("Error creating user: {}", e.getMessage());
            throw new UserAlreadyExistsException(userCreation.email());
        }

        return userEntity;
    }

    @Override
    public UserEntity updateUser(final Long id, final UserModification userModification) {
        existsByEmail(userModification.email());

        final var userEntity = getUserById(id);
        if (userModification.email() != null && !userModification.email().equals(userEntity.getEmail())) {
            existsByEmail(userModification.email());
        }
        userMapper.applyModification(userModification, userEntity);

        return userRepository.save(userEntity);
    }

    @Override
    public void deleteUser(final Long id) {
        userRepository.deleteById(id);
    }

    private void existsByEmail(final String email) {
        if (userRepository.existsByEmail(email)) {
            throw new UserAlreadyExistsException(email);
        }
    }
}
