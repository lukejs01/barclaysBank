package com.luke.barcleys.barclays.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity(name = "user_address")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserAddress {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @NotEmpty(message = "address line 1 cannot be empty")
    private String line1;
    private String line2;
    private String line3;
    @NotEmpty(message = "town cannot be empty")
    private String town;
    @NotEmpty(message = "county cannot be empty")
    private String county;
    @NotEmpty(message = "postcode cannot be empty")
    private String postcode;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "user_id")
    private User user;
}
