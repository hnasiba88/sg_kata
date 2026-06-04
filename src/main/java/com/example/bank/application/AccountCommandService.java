
package com.example.bank.application;

import com.example.bank.domain.*;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

@Service
public class AccountCommandService {

    private final ApplicationEventPublisher publisher;

    public AccountCommandService(ApplicationEventPublisher publisher) {
        this.publisher = publisher;
    }

    public void deposit(int amount) {
        validate(amount);
        publisher.publishEvent(new DepositEvent(amount));
    }

    public void withdraw(int amount) {
        validate(amount);
        publisher.publishEvent(new WithdrawalEvent(amount));
    }

    private void validate(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
    }
}
