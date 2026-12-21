package com.rays.autowiring.constractor;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.xml.XmlBeanFactory;
import org.springframework.core.io.ClassPathResource;

public class TestOrderConstractor {

	public static void main(String[] args) {
		
		BeanFactory factory = new XmlBeanFactory(new ClassPathResource("autowireByConstractor.xml"));
		
		Order order =  factory.getBean("order", Order.class);
		order.orderBook(5);
	}
}
