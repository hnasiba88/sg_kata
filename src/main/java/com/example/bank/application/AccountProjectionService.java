package com.example.bank.application;

import com.example.bank.domain.*;
import com.example.bank.infrastructure.*;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

/**
 * @author nasiba_huseynova
 *
 */

@Service
public class AccountProjectionService {

	private final ProjectionRepository repo;
	private final TransactionRepository transactionRepo;

	public AccountProjectionService(ProjectionRepository repo, TransactionRepository transactionRepo) {
		this.repo = repo;
		this.transactionRepo = transactionRepo;
	}

	private ProjectionEntity getProjection() {
		return repo.findById(1L).orElseGet(() -> repo.save(new ProjectionEntity()));
	}

	@EventListener
	public void onDeposit(DepositEvent e) {
		ProjectionEntity p = getProjection();
		int newBalance = p.getBalance() + e.getAmount();
		p.setBalance(newBalance);
		repo.save(p);
		transactionRepo.save(new TransactionEntity("DEPOSIT", e.getAmount(), newBalance));
	}

	@EventListener
	public void onWithdraw(WithdrawalEvent e) {
		ProjectionEntity p = getProjection();
		int newBalance = p.getBalance() - e.getAmount();
		p.setBalance(newBalance);
		repo.save(p);
		transactionRepo.save(new TransactionEntity("WITHDRAW", e.getAmount(), newBalance));
	}

	public int getBalance() {
		return getProjection().getBalance();
	}
}