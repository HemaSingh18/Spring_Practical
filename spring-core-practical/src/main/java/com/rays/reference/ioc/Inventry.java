package com.rays.reference.ioc;

public class Inventry {
  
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
