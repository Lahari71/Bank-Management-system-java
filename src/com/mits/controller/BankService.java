package com.mits.controller;
import java.util.HashMap;
import com.mits.model.Customer;
import com.mits.model.Account;
import com.mits.model.CurrentAccount;
import com.mits.model.SavingsAccount;
public class BankService {
	HashMap<Integer,Customer> customers=new HashMap<Integer,Customer>();
	HashMap<Integer,Account> accounts=new HashMap<Integer,Account>();
	
	public void createCustomer(int id,String name)
	{
		Customer customer=new Customer(id,name);
		customers.put(id,customer);
		System.out.println("customer created successfully....");
	}	
	public void createAccount(int c_id, int ac_id, String acc_name, String type, double balance) {
		if(customers.containsKey(c_id))
				{
			if(type.equalsIgnoreCase("savings"))
			{
				Account account=new SavingsAccount(ac_id,acc_name,customers.get(c_id),balance);
				accounts.put(ac_id,account);
				System.out.println("savings account created succesfully");
			}
			else
			{
				if(type.equalsIgnoreCase("current"))
				{
					Account account=new CurrentAccount(ac_id,acc_name,customers.get(c_id),balance);
					accounts.put(ac_id,account);
					System.out.println("current account created succesfully");
				}
				
				else
				{
					System.out.println("Invalid account type....");
				}
			}
				}
		else
		{
			System.out.println("Invalid Customer id.......");
		}
			
	}
	public void withdraw(int acc_no,double amount)
	{
		if(accounts.containsKey(acc_no))
			{
			Account account=accounts.get(acc_no);
			boolean status=account.withdraw(amount);
			if(status)
				{
				System.out.println("withdraw succesfull.. your current balance"+account.getBalance());
				}
			else
			{
				System.out.println("Insufficient balance...");
			}
		}
	}
	public void deposit(int acc_no,double amount)
	{
		if(accounts.containsKey(acc_no))
		{
			Account account=accounts.get(acc_no);
			account.deposit(amount);
			System.out.println("deposit succesfull.. your current balance"+account.getBalance());
				
			}
	}
	public void availablebalance(int acc_no)
	{
		if(accounts.containsKey(acc_no))
		{
			Account account=accounts.get(acc_no);
			System.out.println(" your current balance is "+account.getBalance());
				
			}
	}
	public void viewaccount(int acc_no)
	{
		if(accounts.containsKey(acc_no))
		{
			Account account=accounts.get(acc_no);
			System.out.println(" your current balance is "+account);
		}
	}
	
}
		
	