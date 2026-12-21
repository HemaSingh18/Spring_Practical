package com.rays.autowiring.bytype;

public class Payment {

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
