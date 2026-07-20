package com.nit.test;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.nit.beans.Customer;
import com.nit.config.AppConfig;

public class Main {
	public static void main(String[] args) {
		try(AnnotationConfigApplicationContext context =
				new AnnotationConfigApplicationContext(AppConfig.class)){
			Customer c1 = context.getBean(Customer.class);
			c1.setCustomerId(1234);
			c1.setBank("hdfc");
			c1.setCustomerName("Kshitija");
			c1.deposite(10000);
			c1.withdraw(5000);
			c1.displayDetails();
		}
	}
}
