package org.booleanuk.demo.model.service;

import org.booleanuk.demo.model.dto.UserDto;
import org.booleanuk.demo.model.jpa.UserEntity;
import org.booleanuk.demo.model.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<UserDto.Response> findAll() {
        return userRepository.findAll().stream().map(UserDto.Response::new).toList();
    }

    public Optional<UserEntity> findById(int id) {
        return userRepository.findById(id);
    }

    public UserEntity save(UserEntity user) {
        return userRepository.save(user);
    }

    public Optional<UserEntity> update(Integer id, UserDto.Request dto) {
        return userRepository.findById(id).map(existing -> {
            existing.setUsername(dto.getUsername());
            return userRepository.save(existing);
        });
    }

    public void deleteById(int id) {
        userRepository.deleteById(id);
    }
}
