package org.booleanuk.demo.controller;

import org.booleanuk.demo.model.jpa.UserEntity;
import org.booleanuk.demo.model.repository.MessageRepository;
import org.booleanuk.demo.model.repository.UserRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/utils")
public class UtilsController {
    private final UserRepository userRepository;
    private final MessageRepository messageRepository;

    public UtilsController(UserRepository userRepository, MessageRepository messageRepository) {
        this.userRepository = userRepository;
        this.messageRepository = messageRepository;
    }

    @GetMapping
    public String initialize() {
        userRepository.deleteAll();
        messageRepository.deleteAll();

        UserEntity user1 = new UserEntity("user1");
        UserEntity user2 = new UserEntity("user2");
        List.of(user1, user2).forEach(userRepository::save);

        return "Database initialized";
    }
}
