package com.example.bank.infrastructure;


import javax.persistence.*;

/**
 * @author nasiba_huseynova
 *
 */

@Entity
public class ProjectionEntity {
	@Id
	private Long id = 1L;
	private int balance = 0;

	public int getBalance() {
		return balance;
	}

	public void setBalance(int balance) {
		this.balance = balance;
	}
}
