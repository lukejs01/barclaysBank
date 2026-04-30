package com.luke.barcleys.barclays.repository;

import com.luke.barcleys.barclays.entity.BankAccount;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BankAccountRepository extends JpaRepository<BankAccount,Integer> {
    BankAccount findByAccountNumber(String accountNumber);
}
