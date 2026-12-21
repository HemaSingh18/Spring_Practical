package com.rays.autowiring.bytype;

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

	public void orderBook(int items) {

		double perBookPrice = 100;

		double payAmt = perBookPrice * items;

		int remainingStock = inventry.soldBook(items);

		double remainingBalance = payment.pay(payAmt);

		System.out.println("perBook amt is: " + perBookPrice);
		System.out.println("total item to be order: " + items);
		System.out.println("total payAmt is: " + payAmt);
		System.out.println("remaining balance is: " + remainingBalance);
		System.out.println("remainingStock is: " + remainingStock);
		System.out.println("order confirmed");

	}
}
