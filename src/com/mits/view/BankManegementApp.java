package com.mits.view;
import java.util.*;
import com.mits.controller.BankService;
public class BankManegementApp {
	public static void main(String []args)
	{
		BankService bank=new BankService();
Scanner sc=new Scanner(System.in);
int service=0;
do
{
System.out.println("select the service \n 1.create customer\n 2. create account \n 3.withdraw\n 4.deposit\n 5.view balance\n 6.view account\n 7.exit\n  ******************************");
 service=sc.nextInt();
switch(service)
{
case 1:
{
	System.out.println("enter id:");
	int id=sc.nextInt();
	System.out.println("enter name:");
	String name=sc.next();
	bank.createCustomer(id, name);
	break;
}
case 2:
{
	System.out.println("customer id:");
	int c_id=sc.nextInt();
	System.out.println("account id:");
	int ac_id=sc.nextInt();
	System.out.println("enter account name:");
	String acc_name=sc.next();
	System.out.println("enter account type:");
	String type=sc.next();
	System.out.println("enter balance:");
	double balance=sc.nextDouble();
	bank.createAccount(c_id,ac_id,acc_name,type,balance);
	break;
}
case 3:
{
	System.out.println("Enter AccountNumber");
	int acc_no=sc.nextInt();
	System.out.println("Enter amount to withdraw");
	double amount=sc.nextDouble();
	bank.withdraw(acc_no,amount);
	break;
}
case 4:
{
	System.out.println("Enter Account Number");
	int acc_no=sc.nextInt();
	System.out.println("Enter amount to deposit");
	double amount=sc.nextDouble();
	bank.deposit(acc_no,amount);
	break;
}
case 5:
{
	System.out.println("Enter AccountNumber");
	int acc_no=sc.nextInt();
	bank.availablebalance(acc_no);
	break;
}
case 6:{
	System.out.println("Enter AccountNumber");
	int acc_no=sc.nextInt();
	bank.viewaccount(acc_no);
	break;	
}
case 7:{
	System.out.println("thank you for using bank services....");
	break;	
}
default:{
	System.out.println("Invalid service...");
}
}
}while(service!=7);
sc.close();
}
}