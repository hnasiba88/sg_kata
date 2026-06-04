package com.example.bank.domain;

/**
 * @author nasiba_huseynova
 *
 */

public class WithdrawalEvent {

	private final int amount;

	public WithdrawalEvent(int amount) {
		this.amount = amount;
	}

	public int getAmount() {
		return amount;
	}
}
