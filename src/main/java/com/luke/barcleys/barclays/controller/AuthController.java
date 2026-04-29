package com.luke.barcleys.barclays.controller;

import com.luke.barcleys.barclays.processor.AuthProcessor;
import com.luke.barcleys.barclays.request.LoginRequest;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "v1/auth")
@AllArgsConstructor
public class AuthController {
    private AuthProcessor authProcessor;

    @PostMapping(value = "/login")
    public ResponseEntity<?> login(@Valid @RequestBody LoginRequest loginRequest) {
        return authProcessor.login(loginRequest.getUsername(), loginRequest.getPassword());
    }
}
