package com.rays.autowiring.constractor;

public class Payment {

	private double balance;

	public Payment(double balance) {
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
