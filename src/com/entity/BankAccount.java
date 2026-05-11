package com.entity;
import java.util.List;
import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;

@Entity
public class BankAccount {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int accountId;
	private long accountNumber;
	private String accountType;
	private Double accountBalance;
	private String accounStatus;

	@OneToOne(mappedBy = "account")
	private Customer customer;

	@OneToMany(cascade = CascadeType.ALL, mappedBy = "accountId",orphanRemoval = true)
	private List<BankTransactions> bankTransactions;

	public int getAccountId() {
		return accountId;
	}

	public void setAccountId(int accountId) {
		this.accountId = accountId;
	}

	public long getAccountNumber() {
		return accountNumber;
	}

	public void setAccountNumber(long accountNumber) {
		this.accountNumber = accountNumber;
	}

	public String getAccountType() {
		return accountType;
	}

	public void setAccountType(String accountType) {
		this.accountType = accountType;
	}

	public double getAccountBalance() {
		return accountBalance;
	}

	public void setAccountBalance(Double accountBalance) {
		this.accountBalance = accountBalance;
	}

	public String getAccounStatus() {
		return accounStatus;
	}

	public void setAccounStatus(String accounStatus) {
		this.accounStatus = accounStatus;
	}

	public Customer getCustomer() {
		return customer;
	}

	public void setCustomer(Customer customer) {
		this.customer = customer;
	}

	public List<BankTransactions> getBankTransactions() {
		return bankTransactions;
	}

	public void setBankTransactions(List<BankTransactions> bankTransactions) {
		this.bankTransactions = bankTransactions;
	}

	@Override
	public String toString() {
		return "BankAccount [accountId=" + accountId + ", accountNumber=" + accountNumber + ", accountType="
				+ accountType + ", accountBalance=" + accountBalance + ", accounStatus=" + accounStatus + ", customer="
				+ customer + ", bankTransactions=" + bankTransactions + "]";
	}

}
