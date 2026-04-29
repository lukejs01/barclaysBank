package com.luke.barcleys.barclays.repository;

import com.luke.barcleys.barclays.entity.AccountSequence;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface AccountSequenceRepository extends JpaRepository<AccountSequence,Integer> {
    @Query(value = "select * from account_sequence limit 1", nativeQuery = true)
    AccountSequence fetchSequence();
}
