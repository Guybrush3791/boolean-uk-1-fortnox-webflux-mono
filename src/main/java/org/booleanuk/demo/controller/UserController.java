package org.booleanuk.demo.controller;

import org.booleanuk.demo.model.dto.UserDto;
import org.booleanuk.demo.model.jpa.UserEntity;
import org.booleanuk.demo.model.service.UserService;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

import java.util.List;

@RestController
@RequestMapping("/api/user")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public Mono<List<UserDto.Response>> findAll() {
        return Mono.fromCallable(() -> userService.findAll())
                .subscribeOn(Schedulers.boundedElastic());
    }

    @PostMapping
    public Mono<UserEntity> create(@RequestBody UserDto.Request dto) {
        UserEntity user = new UserEntity(dto);
        return Mono.fromCallable(() -> userService.save(user))
                .subscribeOn(Schedulers.boundedElastic());
    }

}
