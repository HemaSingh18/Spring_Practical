package com.rays.autowiring.byname;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import com.rays.autowiring.Inventory;
import com.rays.autowiring.Payment;

@Component("O")
public class Order {

	@Autowired
	@Qualifier("inventory")
	private Inventory  inventory;
	
	@Autowired
	@Qualifier("payment")
	private Payment payment;

	public Inventory  getInventory () {
		return inventory;
	}

	public void setInventory (Inventory  inventry) {
		this.inventory = inventory;
	}

	public Payment getPayment() {
		return payment;
	}

	public void setPayment(Payment payment) {
		this.payment = payment;
	}

	public void placeOrder(int item) {

		double perBookPrice = 100;

		double payAmt = perBookPrice * item;

		int remainingStock = inventory.soldBook(item);

		double remainingBalance = payment.pay(payAmt);

		System.out.println("perBook amt is: " + perBookPrice);
		System.out.println("total item to be order: " + item);
		System.out.println("total payAmt is: " + payAmt);
		System.out.println("remaining balance is: " + remainingBalance);
		System.out.println("remainingStock is: " + remainingStock);
		System.out.println("order confirmed");

	}
}