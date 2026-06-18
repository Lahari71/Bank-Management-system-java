package com.mits.model;
public class SavingsAccount extends Account {
final double MINIMUM_BALANCE=1000;
	public SavingsAccount(int id, String name, Customer customer, double balance) {
		super(id, name, customer, balance);
		
	}

	@Override
	public boolean withdraw(double amount) {
		double bal=getBalance();
		if(bal-amount>=MINIMUM_BALANCE)
		{
			bal-=amount;
			setBalance(bal);
			return true;
		}
		else
		{
			return false;
		}
	}
	

}
