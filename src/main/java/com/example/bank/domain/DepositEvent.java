
package com.example.bank.domain;

public class DepositEvent {
	private final int amount;

	public DepositEvent(int amount) {
		this.amount = amount;
	}

	public int getAmount() {
		return amount;
	}
}
