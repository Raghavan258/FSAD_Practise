package com.klu.main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.klu.config.AppConfig;
import com.klu.model.Order;

public class MainApp {
	
	private static ApplicationContext context1;
	private static ApplicationContext context;

	public static void main(String[] args) {
		context = new AnnotationConfigApplicationContext(AppConfig.class);
		Order or=context.getBean(Order.class);
		or.display();
		context1 = new ClassPathXmlApplicationContext("applicationContext.xml");
		Order or1=context1.getBean(Order.class);
		or1.display();
	
		
		
	
	}
	
}