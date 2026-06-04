package com.example.bank.api.dto;

import java.time.LocalDate;

/**
 * @author nasiba_huseynova
 *
 */

public class StatementLine {
	private LocalDate date;
	private Integer credit;
	private Integer debit;
	private int balance;

	public StatementLine(LocalDate date, Integer credit, Integer debit, int balance) {
		this.date = date;
		this.credit = credit;
		this.debit = debit;
		this.balance = balance;
	}

	public LocalDate getDate() {
		return date;
	}

	public Integer getCredit() {
		return credit;
	}

	public Integer getDebit() {
		return debit;
	}

	public int getBalance() {
		return balance;
	}
}