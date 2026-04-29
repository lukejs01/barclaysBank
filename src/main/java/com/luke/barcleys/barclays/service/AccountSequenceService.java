package com.luke.barcleys.barclays.service;

import com.luke.barcleys.barclays.entity.AccountSequence;
import com.luke.barcleys.barclays.repository.AccountSequenceRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class AccountSequenceService {
    private AccountSequenceRepository accountSequenceRepository;

    public String getNextSequence() {
        int maxSequenceLength = 8;
        AccountSequence accountSequence = accountSequenceRepository.fetchSequence();
        accountSequence.setSequence(accountSequence.getSequence() + 1);
        accountSequenceRepository.save(accountSequence);
        String sequenceString = String.valueOf(accountSequence.getSequence());
        return "0".repeat(Math.max(0, maxSequenceLength - sequenceString.length())) +
                sequenceString;
    }
}
