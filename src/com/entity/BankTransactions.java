package com.entity;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;

@Entity
public class BankTransactions {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int transactionId;
	private String transactionType;
	private Double transcationAmmount;

	@ManyToOne
	@JoinColumn(name = "AccountId")
	private BankAccount accountId;

	public int getTransactionId() {
		return transactionId;
	}

	public void setTransactionId(int transactionId) {
		this.transactionId = transactionId;
	}

	public String getTransactionType() {
		return transactionType;
	}

	public void setTransactionType(String transactionType) {
		this.transactionType = transactionType;
	}

	public double getTranscationAmmount() {
		return transcationAmmount;
	}

	public void setTranscationAmmount(Double transcationAmmount) {
		this.transcationAmmount = transcationAmmount;
	}

	public BankAccount getAccountId() {
		return accountId;
	}

	public void setAccountId(BankAccount accountId) {
		this.accountId = accountId;
	}

	@Override
	public String toString() {
		return "BankTransactions [transactionId=" + transactionId + ", transactionType=" + transactionType
				+ ", transcationAmmount=" + transcationAmmount + "]";
	}

}
