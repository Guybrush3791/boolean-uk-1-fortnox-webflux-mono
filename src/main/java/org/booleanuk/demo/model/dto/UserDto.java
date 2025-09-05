package org.booleanuk.demo.model.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.booleanuk.demo.model.jpa.Message;
import org.booleanuk.demo.model.jpa.UserEntity;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class UserDto {
    @Data
    @AllArgsConstructor
    public static class Request {
        private String username;
    }

    @Data
    @AllArgsConstructor
    public static class Response {
        private int id;
        private String username;

        List<MessageDto.Response> messages;

        public Response(UserEntity user) {
            setId(user.getId());
            setUsername(user.getUsername());
            setMessages(Optional.ofNullable(user.getMessages())
                    .orElseGet(ArrayList::new)
                    .stream()
                    .map(MessageDto.Response::new)
                    .toList());
        }
    }
}
