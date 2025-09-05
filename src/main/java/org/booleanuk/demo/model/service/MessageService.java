package org.booleanuk.demo.model.service;

import org.booleanuk.demo.model.dto.MessageDto;
import org.booleanuk.demo.model.jpa.Message;
import org.booleanuk.demo.model.jpa.UserEntity;
import org.booleanuk.demo.model.repository.MessageRepository;
import org.booleanuk.demo.model.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MessageService {
    private final MessageRepository messageRepository;
    private final UserRepository userRepository;

    public MessageService(MessageRepository messageRepository, UserRepository userRepository) {
        this.messageRepository = messageRepository;
        this.userRepository = userRepository;
    }

    public Optional<Message> findById(int id) {
        return messageRepository.findById(id);
    }

    public List<Message> findByUserId(int userId) {
        return messageRepository.findByUserId(userId);
    }

    public List<Message> findForUserOrBroadcast(int userId) {
        return messageRepository.findForUserOrBroadcast(userId);
    }

    public Message save(MessageDto.RequestWithoutUser dto) {
        return messageRepository.save(new Message(dto.getText()));
    }

    public Message save(MessageDto.RequestWithUser dto) {
        UserEntity user = userRepository.findById(dto.getTargetUserId())
                .orElseThrow(() -> new IllegalArgumentException("User not found with id: " + dto.getTargetUserId()));
        return messageRepository.save(new Message(dto.getText(), dto.getTargetUserId(), user));
    }
}
