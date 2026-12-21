package com.rays.autowiring.byname;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.xml.XmlBeanFactory;
import org.springframework.core.io.ClassPathResource;

public class TestOrderByName {

	public static void main(String[] args) {
		
		BeanFactory factory = new XmlBeanFactory(new ClassPathResource("autowireByName.xml"));
		
		Order o = factory.getBean("order", Order.class);
		
		o.orderBook(15);
	}
}
