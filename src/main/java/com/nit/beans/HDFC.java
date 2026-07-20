package com.nit.beans;

import org.springframework.stereotype.Component;

@Component
public class HDFC implements Bank{

	private double amount;
	
	@Override
	public double getAmount() {
		return this.amount;
	}

	@Override
	public void setAmount(double amount) {
		if(amount > 0) {
			this.amount = amount;
			System.out.println("Initial Balance of Rs."+amount+" added successfully");
		}else {
			throw new IllegalArgumentException("Invalid amount entered Please try again");
		}
	}

	@Override
	public String deposite(double amount) {
		if(amount > 0) {
			this.amount += amount;
		}else {
			return "Enter valid amount for deposite";
		}
		return "Deposite of Rs."+amount+" successfull!";
	}

	@Override
	public String withdraw(double amount) {
		if(amount > this.amount) {
			return "Withdraw of Rs."+amount+" Failed Insuffisient funds!!";
		}else {
			this.amount -= amount;
		}
		return "Withdraw of Rs."+amount+" successfull!";
	}
	
	@Override
	public String toString() {
		return "Current balance is Rs."+this.amount;
	}

}
