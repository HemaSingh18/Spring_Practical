package com.rays.autowiring.constractor;

public class Order {

	private Payment payment;
	private Inventry inventry;

	public Order(Payment payment, Inventry inventry) {

		this.payment = payment;
		this.inventry = inventry;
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
