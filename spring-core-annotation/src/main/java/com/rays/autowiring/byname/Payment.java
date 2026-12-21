package com.rays.autowiring.byname;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component("P")
public class Payment {

	@Value("10000")
	private double balance;

	public double getBalance() {
		return balance;
	}

	public void setBalance(double balance) {
		this.balance = balance;
	}

	public double pay(double amount) {

		if (amount > this.balance) {

			throw new RuntimeException("Insufficient balance");
		}

		this.balance = this.balance - amount;

		return this.balance;

	}
}
