package com.nit.beans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Customer {
	private int customerId;
	private String customerName;
	private Bank bank;
	
	@Autowired
	private BankFactory bankFactory;
	
	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}
	
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}
	
	public void setBank(String bankType) {
		bank = bankFactory.createBank(bankType);
	}
	
	public void deposite(double amount) {
		System.out.println(bank.deposite(amount));
	}
	
	public void withdraw(double amount) {
		System.out.println(bank.withdraw(amount));
	}
	
	public void displayDetails() {
		System.out.println("Customer ID: "+customerId);
		System.out.println("Customer Name: "+customerName);
		System.out.println(bank.toString());
	}
}
