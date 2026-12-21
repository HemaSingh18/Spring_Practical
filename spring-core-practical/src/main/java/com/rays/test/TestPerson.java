package com.rays.test;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.xml.XmlBeanFactory;
import org.springframework.core.io.ClassPathResource;

public class TestPerson {

	
	public static void main(String[] args) {
		
		BeanFactory factory = new XmlBeanFactory(new ClassPathResource("Test.xml"));
		
		Person p = factory.getBean("p", Person.class);
		
		System.out.println("name :"+p.getName());
		System.out.println("address :"+p.getAddress());
	}
}
