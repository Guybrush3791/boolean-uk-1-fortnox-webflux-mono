package org.booleanuk.demo.model.jpa;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.booleanuk.demo.model.dto.MessageDto;

import java.time.LocalDate;

@Entity
@Table(name = "messages")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Message {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String text;
    private LocalDate date;
    private Integer targetUserId = null;

    @ManyToOne
    @JoinColumn(nullable = true)
    private UserEntity user;

    public Message(String text, int targetUserId, UserEntity user) {
        setText(text);
        setTargetUserId(targetUserId);
        setUser(user);
        setDate(LocalDate.now());
    }

    public Message(String text) {
        setText(text);
        setDate(LocalDate.now());
        setTargetUserId(null);
    }
}
