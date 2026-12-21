package com.java.encapsulation;

public class BankAccountObjects {
	public static void main(String[] args) {
		BankAccountUsers b = new BankAccountUsers(24654367,23451234.00,"Maheshgopi");	
		System.out.println("Bank Account Holder Name: "+b.getName());
		System.out.println("Account ID: "+b.getAccountId());
		System.out.println("Account Balance: "+b.getBalance());
	}
}
