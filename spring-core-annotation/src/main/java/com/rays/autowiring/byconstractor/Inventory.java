package com.rays.autowiring.byconstractor;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component("inventory")
public class Inventory {

	@Value("20")
	private int bookStock;

	public int getBookStock() {
		return bookStock;
	}

	public void setBookStock(int bookStock) {
		this.bookStock = bookStock;
	}

	public int sold(int items) {

		this.bookStock = this.bookStock - items;

		return this.bookStock;
	}

}