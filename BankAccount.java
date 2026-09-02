package com.test;

public class BankAccount {
	 int Accno;
	 String accountHolderName;
	 int balance;
	 static int accountNoGenerator=123456;
	 
	 {
		 Accno+=accountNoGenerator++;
		 System.out.print(Accno);
	 }
	
	 
	public static void main(String[] args) {
		
		
		BankAccount b=new BankAccount();
		b.Accno=91;
		b.accountHolderName="chinna";
		b.balance=3000;
		System.out.println(b.Accno);
		System.out.println(b.accountHolderName);
		System.out.println(b.balance);
		BankAccount b1=new BankAccount();
		b1.Accno=92;
		b1.accountHolderName="govindu";
		b1.balance=5000;
		System.out.println(b1.Accno);
		System.out.println(b1.accountHolderName);
		System.out.println(b1.balance);
		BankAccount b2=new BankAccount();
		b2.Accno=93;
		b2.accountHolderName="hari";
		b2.balance=2000;
		System.out.println(b2.Accno);
		System.out.println(b2.accountHolderName);
		System.out.println(b2.balance);

	}

}
