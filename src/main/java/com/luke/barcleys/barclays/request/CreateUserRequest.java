package com.luke.barcleys.barclays.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class CreateUserRequest {
    @NotBlank(message = "name is required")
    @Pattern(regexp = "^\\+[1-9]\\d{1,14}$")
    private String name;
    @Valid
    @NotNull(message = "address object is missing")
    private Address address;
    @NotBlank(message = "phone number is required")
    private String phoneNumber;
    @NotBlank(message = "email is required")
    @Email
    private String email;

    @Data
    @NoArgsConstructor
    public static class Address {
        @NotBlank(message = "line 1 is required")
        private String line1;
        private String line2;
        private String line3;
        @NotBlank(message = "town is required")
        private String town;
        @NotBlank(message = "county is required")
        private String county;
        @NotBlank(message = "postcode is required")
        private String postcode;
    }
}
