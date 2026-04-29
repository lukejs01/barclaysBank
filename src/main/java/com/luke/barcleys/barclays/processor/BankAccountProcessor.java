package com.luke.barcleys.barclays.processor;

import com.luke.barcleys.barclays.entity.BankAccount;
import com.luke.barcleys.barclays.mapper.BankAccountMapper;
import com.luke.barcleys.barclays.request.CreateBankAccountRequest;
import com.luke.barcleys.barclays.response.BankAccountResponse;
import com.luke.barcleys.barclays.service.AccountSequenceService;
import com.luke.barcleys.barclays.service.BankAccountService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Component
@AllArgsConstructor
public class BankAccountProcessor {
    private BankAccountService bankAccountService;
    private AccountSequenceService accountSequenceService;
    private BankAccountMapper bankAccountMapper;

    public ResponseEntity<?> saveBankAccount(CreateBankAccountRequest createBankAccountRequest) {
        BankAccount account = BankAccount.builder()
                .accountType(createBankAccountRequest.getAccountType())
                .name(createBankAccountRequest.getName())
                .accountNumber(accountSequenceService.getNextSequence())
                .sortCode("fix later")
                .balance(0D)
                .currency("GBP")
                .createdTimestamp(LocalDateTime.now())
                .updatedTimestamp(LocalDateTime.now())
                .build();
        bankAccountService.saveBankAccount(account);
        return ResponseEntity.ok().body(bankAccountMapper.toBankAccountResponse(account));
    }

    public ResponseEntity<?> getAllBankAccounts() {
        List<BankAccountResponse> mappedResponse = new ArrayList<>();
        bankAccountService.getAllBankAccounts().forEach(bankAccount -> {mappedResponse.add(bankAccountMapper.toBankAccountResponse(bankAccount));});
        return ResponseEntity.ok().body(mappedResponse);
    }
}
