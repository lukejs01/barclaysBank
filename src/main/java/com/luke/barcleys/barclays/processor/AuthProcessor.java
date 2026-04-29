package com.luke.barcleys.barclays.processor;

import com.luke.barcleys.barclays.entity.UserAuth;
import com.luke.barcleys.barclays.exception.UserAuthNotFoundException;
import com.luke.barcleys.barclays.security.JwtUtil;
import com.luke.barcleys.barclays.service.UserAuthService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
public class AuthProcessor {
    private UserAuthService userAuthService;

    public ResponseEntity<?> login(String username, String password) {
        UserAuth userAuth = userAuthService.fetchUserAuthByUsernameAndPassword(username, password);
        if (userAuth == null) {
            throw new UserAuthNotFoundException("Username or password is invalid or user does not exist");
        }
        return ResponseEntity.ok(JwtUtil.generateToken(username));
    }
}
