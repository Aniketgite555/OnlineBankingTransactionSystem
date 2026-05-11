package com.services;

public interface BankServices {
	
	public void createCustomerAccount();
	public void getCustomerById();
	public void updateCustomer();
	public void deleteCustomer();
	public void getAccountDetails();
	public void checkBalance();
	public void depositMoney();
	public void withdrawMoney();
	public void transferMoney();
	public void getTransactionByAcccount();
	public void getTransactionByAmount();

}
