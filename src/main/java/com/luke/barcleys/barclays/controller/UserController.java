package com.luke.barcleys.barclays.controller;

import com.luke.barcleys.barclays.processor.UserProcessor;
import com.luke.barcleys.barclays.request.CreateUserRequest;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/v1/users")
@AllArgsConstructor
public class UserController {
    private final UserProcessor userProcessor;

    @PostMapping
    public ResponseEntity<?> createUser(@Valid @RequestBody CreateUserRequest createUserRequest) {
        return userProcessor.createUser(createUserRequest);
    }

    @GetMapping(value = "/{userId}")
    public ResponseEntity<?> getUser(@PathVariable("userId") Integer userId) {
        return userProcessor.fetchUserById(userId);
    }

    @PutMapping(value = "/{userId}")
    public ResponseEntity<?> updateUser(@PathVariable("userId") int userId, @Valid @RequestBody CreateUserRequest createUserRequest) {
        return userProcessor.updateUser(userId, createUserRequest);
    }

    @DeleteMapping(value = "/{userId}")
    public ResponseEntity<?> deleteUser(@PathVariable("userId") int userId) {
        return userProcessor.deleteUser(userId);
    }
}
