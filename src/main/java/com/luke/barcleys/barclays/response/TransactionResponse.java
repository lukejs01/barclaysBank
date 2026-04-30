package com.luke.barcleys.barclays.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TransactionResponse {
    private String id;
    private Double amount;
    private String currency;
    private String type;
    private String reference;
    private String userId;
    private LocalDateTime createdTimestamp;
}
