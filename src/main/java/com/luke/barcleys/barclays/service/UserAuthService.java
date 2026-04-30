package com.luke.barcleys.barclays.service;

import com.luke.barcleys.barclays.entity.UserAuth;
import com.luke.barcleys.barclays.repository.UserAuthRepository;
import io.micrometer.common.util.StringUtils;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@AllArgsConstructor
public class UserAuthService {
    private UserAuthRepository userAuthRepository;

    public UserAuth fetchUserAuthByUsernameAndPassword(String username, String password) {
        return userAuthRepository.fetchUserAuthByUsernameAndPassword(username, password);
    }
}
