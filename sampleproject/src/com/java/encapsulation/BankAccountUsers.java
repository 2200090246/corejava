package com.java.encapsulation;

public class BankAccountUsers {

	private long accountId;
	private double balance;
	private String name;
	public BankAccountUsers(long accountId, double balance, String name) {
		super();
		this.accountId = accountId;
		this.balance = balance;
		this.name = name;
	}
	public long getAccountId() {
		return accountId;
	}
	public void setAccountId(long accountId) {
		this.accountId = accountId;
	}
	public double getBalance() {
		return balance;
	}
	public void setBalance(double balance) {
		this.balance = balance;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	

}
