package com.rays.autowiring.byset;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.rays.autowiring.byconstractor.Order;

public class TestOrderBySet {

	public static void main(String[] args) {

		ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");

		Order o = context.getBean("order", Order.class);

		o.order(5);
	}
}
