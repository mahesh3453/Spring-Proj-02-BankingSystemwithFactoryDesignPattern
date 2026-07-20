package com.nit.beans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ConcreteBankFactory implements BankFactory {

	@Autowired
	private SBI sbi;
	@Autowired
	private HDFC hdfc;
	@Override
	public Bank createBank(String bankType) {
		Bank bank;
		if(bankType.equalsIgnoreCase("sbi")) {
			bank = sbi;
		}else if(bankType.equalsIgnoreCase("hdfc")){
			bank = hdfc;
		}else {
			throw new IllegalArgumentException("Invalid bank name!");
		}
		return bank;
	}
}
