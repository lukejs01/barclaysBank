package com.luke.barcleys.barclays.mapper;

import com.luke.barcleys.barclays.entity.BankAccount;
import com.luke.barcleys.barclays.response.BankAccountResponse;
import org.springframework.stereotype.Component;

@Component
public class BankAccountMapper {
    public BankAccountResponse toBankAccountResponse(BankAccount bankAccount) {
        return BankAccountResponse.builder()
                .accountNumber(bankAccount.getAccountNumber())
                .sortCode(bankAccount.getSortCode())
                .name(bankAccount.getName())
                .accountType(bankAccount.getAccountType())
                .balance(bankAccount.getBalance())
                .currency(bankAccount.getCurrency())
                .createdTimestamp(bankAccount.getCreatedTimestamp())
                .updatedTimestamp(bankAccount.getUpdatedTimestamp())
                .build();
    }
}
