package com.luke.barcleys.barclays.processor;

import com.luke.barcleys.barclays.entity.User;
import com.luke.barcleys.barclays.entity.UserAddress;
import com.luke.barcleys.barclays.exception.UserNotFoundException;
import com.luke.barcleys.barclays.mapper.UserMapper;
import com.luke.barcleys.barclays.request.CreateUserRequest;
import com.luke.barcleys.barclays.service.UserService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Slf4j
@Component
@AllArgsConstructor
public class UserProcessor {
    private UserService userService;
    private UserMapper userMapper;

    public ResponseEntity<?> createUser(CreateUserRequest createUserRequest) {
        User user = User.builder()
                .name(createUserRequest.getName())
                .email(createUserRequest.getEmail())
                .phoneNumber(createUserRequest.getPhoneNumber())
                .createdTimestamp(LocalDateTime.now())
                .updatedTimestamp(LocalDateTime.now())
                .build();
        userService.saveUser(user);

        CreateUserRequest.Address address = createUserRequest.getAddress();
        UserAddress userAddress = UserAddress.builder()
                .user(user)
                .line1(address.getLine1())
                .line2(address.getLine2())
                .line3(address.getLine3())
                .town(address.getTown())
                .county(address.getCounty())
                .postcode(address.getPostcode())
                .build();
        userService.saveUserAddress(userAddress);
        return ResponseEntity.ok(userMapper.toUserResponse(user, userAddress));
    }

    public ResponseEntity<?> fetchUserById(Integer userId) {
        User user = userService.fetchUserById(userId);
        if (user == null) {
            throw new UserNotFoundException("User not found with id: " + userId);
        }
        UserAddress userAddress = userService.fetchUserAddressByUserId(userId);
        if (userAddress == null) {
            throw new UserNotFoundException("User address not found with id: " + userId);
        }
        return ResponseEntity.ok(userMapper.toUserResponse(user, userAddress));
    }

    public ResponseEntity<?> updateUser(int userId, CreateUserRequest createUserRequest)
    {
        User user = userService.fetchUserById(userId);
        if (user == null) {
            throw new UserNotFoundException("User not found with id: " + userId);
        }
        UserAddress userAddress = userService.fetchUserAddressByUserId(userId);
        if (userAddress == null) {
            throw new UserNotFoundException("User address not found with id: " + userId);
        }
        user.setName(createUserRequest.getName());
        user.setEmail(createUserRequest.getEmail());
        user.setPhoneNumber(createUserRequest.getPhoneNumber());
        user.setUpdatedTimestamp(LocalDateTime.now());
        userService.saveUser(user);

        CreateUserRequest.Address address = createUserRequest.getAddress();
        userAddress.setCounty(address.getCounty());
        userAddress.setPostcode(address.getPostcode());
        userAddress.setLine1(address.getLine1());
        userAddress.setLine2(address.getLine2());
        userAddress.setLine3(address.getLine3());
        userService.saveUserAddress(userAddress);
        return ResponseEntity.ok(userMapper.toUserResponse(user, userAddress));
    }

    public ResponseEntity<?> deleteUser(Integer userId) {
        User user = userService.fetchUserById(userId);
        if (user == null) {
            throw new UserNotFoundException("User not found with id: " + userId);
        }
        // need to add some logic around accounts
        userService.deleteUserById(userId);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body("User has been deleted");
    }
}
