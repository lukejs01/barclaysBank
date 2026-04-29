package com.luke.barcleys.barclays.controller;

import com.luke.barcleys.barclays.processor.BankAccountProcessor;
import com.luke.barcleys.barclays.request.CreateBankAccountRequest;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "v1/accounts")
@AllArgsConstructor
public class BankAccountController {
    private BankAccountProcessor bankAccountProcessor;

    @PostMapping
    public ResponseEntity<?> saveBankAccount(@Valid @RequestBody CreateBankAccountRequest createBankAccountRequest) {
        return bankAccountProcessor.saveBankAccount(createBankAccountRequest);
    }

    @GetMapping
    public ResponseEntity<?> getAllAccounts()
    {
        return bankAccountProcessor.getAllBankAccounts();
    }
}
