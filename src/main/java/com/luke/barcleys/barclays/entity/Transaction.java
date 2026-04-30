package com.luke.barcleys.barclays.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity(name = "transaction")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private Double amount;
    private String currency;
    private String reference;
    private String type;
    private LocalDateTime createdTimeStamp;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
}
