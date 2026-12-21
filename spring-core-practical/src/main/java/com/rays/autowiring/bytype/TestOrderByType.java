package com.rays.autowiring.bytype;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.xml.XmlBeanFactory;
import org.springframework.core.io.ClassPathResource;

public class TestOrderByType {

	public static void main(String[] args) {
		
		BeanFactory factory = new XmlBeanFactory(new ClassPathResource("autowireByType.xml"));
		
		Order o = factory.getBean("order", Order.class);
		o.orderBook(10);
	}
}
