package org.booleanuk.demo.model.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.booleanuk.demo.model.jpa.Message;

import java.time.LocalDate;

public class MessageDto {

    @Data
    @AllArgsConstructor
    public static class RequestWithUser {
        private String text;
        private Integer targetUserId;
    }

    @Data
    @AllArgsConstructor
    public static class RequestWithoutUser {
        private String text;
    }

    @Data
    @AllArgsConstructor
    public static class Response {
        private int id;
        private String text;
        private LocalDate date;
        private String username;

        public Response(Message message) {
            setId(message.getId());
            setText(message.getText());
            setDate(message.getDate());
            if (message.getUser() != null) {
                setUsername(message.getUser().getUsername());
            } else {
                setUsername(null);
            }
        }
    }
}
