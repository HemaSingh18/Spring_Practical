package com.rays.autowiring.byname;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component("I")
public class Inventry  {

	@Value("100")
	private int bookStock;

	public int getBookStock() {
		return bookStock;
	}

	public void setBookStock(int bookStock) {
		this.bookStock = bookStock;
	}

	public int soldBook(int item) {

		this.bookStock = this.bookStock - item;

		return this.bookStock;
	}
}
