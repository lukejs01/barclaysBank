package com.luke.barcleys.barclays.mapper;

import com.luke.barcleys.barclays.entity.User;
import com.luke.barcleys.barclays.entity.UserAddress;
import com.luke.barcleys.barclays.response.UserResponse;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {
    public UserResponse toUserResponse(User user, UserAddress userAddress) {
        return UserResponse.builder()
                .id(user.getId())
                .name(user.getName())
                .email(user.getEmail())
                .phoneNumber(user.getPhoneNumber())
                .createdTimestamp(user.getCreatedTimestamp())
                .updatedTimestamp(user.getUpdatedTimestamp())
                .address(
                        UserResponse.Address.builder()
                                .line1(userAddress.getLine1())
                                .line2(userAddress.getLine2())
                                .line3(userAddress.getLine3())
                                .town(userAddress.getTown())
                                .county(userAddress.getCounty())
                                .postcode(userAddress.getPostcode())
                                .build()
                )
                .build();
    }
}
