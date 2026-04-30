package com.luke.barcleys.barclays.exception;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@Slf4j
@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(value = Exception.class)
    public ResponseEntity<?> handleException(Exception e) {
        log.error("Exception caught in GlobalExceptionHandler: {}", e.getMessage());
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ErrorResponse(e.getMessage(),
                HttpStatus.INTERNAL_SERVER_ERROR.value()));
    }

    @ExceptionHandler(value = UserAuthNotFoundException.class)
    public ResponseEntity<?> handleUserAuthNotFoundException(UserAuthNotFoundException e) {
        log.error("User could not be authenticated: {}", e.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ErrorResponse(e.getMessage(),
                HttpStatus.NOT_FOUND.value()));
    }

    @ExceptionHandler(value = UserNotFoundException.class)
    public ResponseEntity<?> handleUserNotFoundException(UserNotFoundException e) {
        log.error("User could not be found: {}", e.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ErrorResponse(e.getMessage(),
                HttpStatus.NOT_FOUND.value()));
    }

    @ExceptionHandler(value = BankAccountNotFoundException.class)
    public ResponseEntity<?> handleBankAccountNotFoundException(BankAccountNotFoundException e) {
        log.error("Bank account could not be found: {}", e.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ErrorResponse(e.getMessage(),
                HttpStatus.NOT_FOUND.value()));
    }

    @ExceptionHandler(value = InvalidTransactionTypeException.class)
    public ResponseEntity<?> handleInvalidTransactionTypeException(InvalidTransactionTypeException e) {
        log.error("Invalid transaction type in request: {}", e.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ErrorResponse(e.getMessage(),
                HttpStatus.BAD_REQUEST.value()));
    }

    @ExceptionHandler(value = InsufficientFundsException.class)
    public ResponseEntity<?> handleInsufficientFundsException(InsufficientFundsException e) {
        log.error("Insufficient founds for relevant account: {}", e.getMessage());
        return ResponseEntity.status(HttpStatus.UNPROCESSABLE_ENTITY).body(new ErrorResponse(e.getMessage(),
                HttpStatus.UNPROCESSABLE_ENTITY.value()));
    }
}
