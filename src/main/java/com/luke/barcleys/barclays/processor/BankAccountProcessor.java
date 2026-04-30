package com.luke.barcleys.barclays.processor;

import com.luke.barcleys.barclays.entity.BankAccount;
import com.luke.barcleys.barclays.entity.Transaction;
import com.luke.barcleys.barclays.entity.User;
import com.luke.barcleys.barclays.enums.TransactionType;
import com.luke.barcleys.barclays.exception.BankAccountNotFoundException;
import com.luke.barcleys.barclays.exception.InsufficientFundsException;
import com.luke.barcleys.barclays.exception.InvalidTransactionTypeException;
import com.luke.barcleys.barclays.exception.UserNotFoundException;
import com.luke.barcleys.barclays.mapper.BankAccountMapper;
import com.luke.barcleys.barclays.mapper.TransactionMapper;
import com.luke.barcleys.barclays.request.CreateBankAccountRequest;
import com.luke.barcleys.barclays.request.CreateTransactionRequest;
import com.luke.barcleys.barclays.response.BankAccountResponse;
import com.luke.barcleys.barclays.security.SecurityUtil;
import com.luke.barcleys.barclays.service.AccountSequenceService;
import com.luke.barcleys.barclays.service.BankAccountService;
import com.luke.barcleys.barclays.service.UserService;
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
    private UserService userService;
    private TransactionMapper transactionMapper;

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

    public ResponseEntity<?> getBankAccountByAccountNumber(String accountNumber) {
        BankAccount bankAccount = bankAccountService.getBankAccountByAccountNumber(accountNumber);
        if (bankAccount == null) {
            throw new BankAccountNotFoundException("Account number " + accountNumber + " not found");
        }
        return ResponseEntity.ok().body(bankAccountMapper.toBankAccountResponse(bankAccount));
    }

    public ResponseEntity<?> createTransaction(String accountNumber, CreateTransactionRequest createTransactionRequest) {
        BankAccount bankAccount = bankAccountService.getBankAccountByAccountNumber(accountNumber);
        if (bankAccount == null) {
            throw new BankAccountNotFoundException("Account number " + accountNumber + " not found");
        }
        Double amount = createTransactionRequest.getAmount();
        TransactionType transactionType = TransactionType.fromString(createTransactionRequest.getType());
        if (transactionType == null) {
            throw new InvalidTransactionTypeException("Invalid transaction type");
        } else if (TransactionType.DEPOSIT.equals(transactionType))
        {
            bankAccount.setBalance(bankAccount.getBalance() + amount);
        }
        else {
            Double balance = bankAccount.getBalance() - amount;
            if (balance < 0) {
                throw new InsufficientFundsException("Insufficient funds for account number " + accountNumber);
            }
            bankAccount.setBalance(balance);
        }
        String username = SecurityUtil.getUsernameFromContext();

        User user = userService.fetchUserByUsername(username);
        if (user == null) {
            throw new UserNotFoundException("User " + username + " not found");
        }

        Transaction transaction = Transaction.builder()
                .amount(amount)
                .currency(createTransactionRequest.getCurrency())
                .type(transactionType.toString())
                .reference(createTransactionRequest.getReference())
                .createdTimeStamp(LocalDateTime.now())
                .user(user)
                .build();
        bankAccountService.saveBankAccount(bankAccount);
        return ResponseEntity.ok().body(transactionMapper.toTransactionResponse(transaction));
    }
}
