package com.luke.barcleys.barclays.service;

import com.luke.barcleys.barclays.entity.User;
import com.luke.barcleys.barclays.entity.UserAddress;
import com.luke.barcleys.barclays.repository.UserAddressRepository;
import com.luke.barcleys.barclays.repository.UserRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@AllArgsConstructor
public class UserService {
    private UserRepository userRepository;
    private UserAddressRepository userAddressRepository;

    public User saveUser(User user) {
        return userRepository.save(user);
    }

    public UserAddress saveUserAddress(UserAddress userAddress) {
        return userAddressRepository.save(userAddress);
    }

    public User fetchUserById(int userId) {
        return userRepository.findById(userId).orElse(null);
    }

    public UserAddress fetchUserAddressByUserId(int userId) {
        return userAddressRepository.findByUserId(userId);
    }

    public void deleteUserById(int userId) {
        userRepository.deleteById(userId);
    }
}

