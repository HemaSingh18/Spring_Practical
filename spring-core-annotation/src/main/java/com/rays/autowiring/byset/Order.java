package com.rays.autowiring.byset;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import com.rays.autowiring.byconstractor.Inventory;
import com.rays.autowiring.byconstractor.Payment;

@Component("order")
public class Order {

	@Autowired
	@Qualifier("payment") //
	private Payment payment;

	@Autowired
	@Qualifier("inventory")
	private Inventory inventory;

	@Autowired
	public void setPayment(Payment payment) {
		this.payment = payment;
	}

	@Autowired
	public void setInventory(Inventory inventory) {
		this.inventory = inventory;
	}

	public void order(int item) {

		double perBook = 100.00;
		double payAmt = item * perBook;

		int remainingStock = inventory.sold(item);
		double remainingBalanace = payment.pay(payAmt);

		System.out.println("perBook amt is: " + perBook);
		System.out.println("total item to be order: " + item);
		System.out.println("total payAmt is: " + payAmt);
		System.out.println("remaining balance is: " + remainingBalanace);
		System.out.println("remainingStock is: " + remainingStock);
		System.out.println("order confirmed");
	}

}