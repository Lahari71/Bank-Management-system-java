package com.mits.model;
public  class CurrentAccount extends Account
{
final double OVERDRAFT_AMOUNT=5000;
	public CurrentAccount(int id, String name, Customer customer, double balance) {
		super(id, name, customer, balance);
		// TODO Auto-generated constructor stub
	}

	@Override
	public boolean withdraw(double amount) {
		double bal=getBalance();
		if(bal-amount>=-OVERDRAFT_AMOUNT) {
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
