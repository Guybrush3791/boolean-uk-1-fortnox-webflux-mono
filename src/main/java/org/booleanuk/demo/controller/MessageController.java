package org.booleanuk.demo.controller;

import org.booleanuk.demo.model.dto.MessageDto;
import org.booleanuk.demo.model.jpa.Message;
import org.booleanuk.demo.model.service.MessageService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

import java.time.Duration;
import java.util.List;

@RestController
@RequestMapping("/api/message")
public class MessageController {
    private final MessageService messageService;

    public MessageController(MessageService messageService) {
        this.messageService = messageService;
    }

    @PostMapping
    public Mono<MessageDto.Response> create(@RequestBody MessageDto.RequestWithUser dto) {
        if (dto.getTargetUserId() == null) {
            System.out.println("userid is null");
            MessageDto.RequestWithoutUser newDto = new MessageDto.RequestWithoutUser(dto.getText());
            return Mono.fromCallable(() -> messageService.save(newDto))
                    .subscribeOn(Schedulers.boundedElastic())
                    .map(MessageDto.Response::new);
        }
        return Mono.fromCallable(() -> messageService.save(dto))
                .subscribeOn(Schedulers.boundedElastic())
                .map(MessageDto.Response::new);
    }

    @GetMapping("/{userId}")
    public Mono<ResponseEntity<List<MessageDto.Response>>> waitForMessageWithUserId(@PathVariable int userId) {
        return pollUntilMessagesForUser(userId)
                .timeout(Duration.ofMinutes(2))
                .map(messages ->
                        ResponseEntity.ok(
                                messages.stream()
                                        .map(MessageDto.Response::new)
                                        .toList()
                        )
                )
                .onErrorReturn(ResponseEntity.notFound().build());
    }

    private Mono<List<Message>> pollUntilMessagesForUser(int userId) {
        return Mono.fromCallable(() -> messageService.findForUserOrBroadcast(userId))
                .subscribeOn(Schedulers.boundedElastic())
                .flatMap(messages -> {
                    if (!messages.isEmpty()) {
                        return Mono.just(messages);
                    } else {
                        return Mono.delay(Duration.ofSeconds(1))
                                .then(pollUntilMessagesForUser(userId));
                    }
                });
    }


}
