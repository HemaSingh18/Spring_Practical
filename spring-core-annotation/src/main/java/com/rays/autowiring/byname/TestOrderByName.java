package com.rays.autowiring.byname;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.rays.autowiring.Order;

public class TestOrderByName {

	
public static void main(String[] args) {
		
		ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");
		
		Order o = context.getBean("order", Order.class);
		
		o.placeOrder(20);
		
	}
}
