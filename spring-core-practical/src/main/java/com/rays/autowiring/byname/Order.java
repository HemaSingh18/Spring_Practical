package com.rays.autowiring.byname;

import com.rays.reference.ioc.Inventry;
import com.rays.reference.ioc.Payment;

public class Order {

	private Inventry inventry;
	private Payment payment;

	public Inventry getInventry() {
		return inventry;
	}

	public void setInventry(Inventry inventry) {
		this.inventry = inventry;
	}

	public Payment getPayment() {
		return payment;
	}

	public void setPayment(Payment payment) {
		this.payment = payment;
	}

	public void orderBook(int item) {

		double perBookPrice = 100;

		double payAmt = perBookPrice * item;

		int remainingStock = inventry.soldBook(item);

		double remainingBalance = payment.pay(payAmt);

		System.out.println("perBook amt is: " + perBookPrice);
		System.out.println("total item to be order: " + item);
		System.out.println("total payAmt is: " + payAmt);
		System.out.println("remaining balance is: " + remainingBalance);
		System.out.println("remainingStock is: " + remainingStock);
		System.out.println("order confirmed");

	}
}
