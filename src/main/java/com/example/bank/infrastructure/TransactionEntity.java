package com.example.bank.infrastructure;

import javax.persistence.*;
import java.time.LocalDate;

/**
 * @author nasiba_huseynova
 *
 */

@Entity
public class TransactionEntity {

	@Id
	@GeneratedValue
	private Long id;

	private String operation; // DEPOSIT / WITHDRAW
	private int amount;
	private int balance;
	private LocalDate date;

	public TransactionEntity() {
	}

	public TransactionEntity(String operation, int amount, int balance) {
		this.operation = operation;
		this.amount = amount;
		this.balance = balance;
		this.date = LocalDate.now();
	}

	// getters
	public String getOperation() {
		return operation;
	}

	public int getAmount() {
		return amount;
	}

	public int getBalance() {
		return balance;
	}

	public LocalDate getDate() {
		return date;
	}
}