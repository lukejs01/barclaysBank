package com.luke.barcleys.barclays.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity(name = "account_sequence")
@Data
@NoArgsConstructor
public class AccountSequence {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(columnDefinition = "int default 0")
    private int sequence;
}
