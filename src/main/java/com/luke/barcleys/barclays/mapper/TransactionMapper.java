package com.luke.barcleys.barclays.mapper;

import com.luke.barcleys.barclays.entity.Transaction;
import com.luke.barcleys.barclays.response.TransactionResponse;
import org.springframework.stereotype.Component;

@Component
public class TransactionMapper {
    public TransactionResponse toTransactionResponse(Transaction transaction) {
         return TransactionResponse.builder()
                .id(transaction.getId().toString())
                .amount(transaction.getAmount())
                .currency(transaction.getCurrency())
                .type(transaction.getType())
                .reference(transaction.getReference())
                .userId(transaction.getUser().getId().toString())
                .createdTimestamp(transaction.getCreatedTimeStamp())
                .build();
    }
}
