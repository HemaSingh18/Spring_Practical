package com.rays.autowiring.constractor;

public class Inventry {

	private int bookstock;

	public Inventry(int bookstock) {
		this.bookstock = bookstock;
	}

	public int soldBook(int item) {

		this.bookstock = this.bookstock - item;
		return this.bookstock;
	}
}
