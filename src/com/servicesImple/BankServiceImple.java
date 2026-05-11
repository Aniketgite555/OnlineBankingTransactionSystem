package com.servicesImple;

import java.util.List;
import java.util.Scanner;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import com.entity.BankAccount;
import com.entity.BankTransactions;
import com.entity.Customer;
import com.services.BankServices;
import com.util.HibernateUtil;

public class BankServiceImple implements BankServices {

	Scanner sc = new Scanner(System.in);

	@Override
	public void createCustomerAccount() {
		System.out.println("ENTER NUMBER OF ACCOUNT YOU HAVE TO CREATE:");
		int accounts = sc.nextInt();
		SessionFactory sf = HibernateUtil.getSessionFactory();

		for (int i = 1; i <= accounts; i++) {
			Session session = sf.openSession();
			Transaction tx = session.beginTransaction();
			Customer customer = new Customer();
			BankAccount bankAccount = new BankAccount();
			System.out.println("ENTER CUSTOMER NAME:");
			customer.setCustomerName(sc.next());
			System.out.println("ENTER CUSTOMER EMAIL ID:");
			customer.setEmailId(sc.next());
			System.out.println("ENTER CUSTOMER CONTACT NUMBER:");
			customer.setContactNumber(sc.nextLong());
			System.out.println("ENTER CUSTOMER ADDRESS:");
			customer.setCustomerAddress(sc.next());
			System.out.println("ENTER ACCOUNT NUMBER:");
			bankAccount.setAccountNumber(sc.nextLong());
			System.out.println("ENTER ACCOUNT TYPE:");
			bankAccount.setAccountType(sc.next());
			System.out.println("ENTER ACCOUNT BALANCE:");
			bankAccount.setAccountBalance(sc.nextDouble());
			System.out.println("ENTER ACCOUNT STATUS:");
			bankAccount.setAccounStatus(sc.next());
			customer.setAccount(bankAccount);
			session.saveOrUpdate(customer);
			tx.commit();

		}

	}

	@Override
	public void getCustomerById() {
		System.out.println("ENTER CUSTOMER ID :");
		int id = sc.nextInt();
		SessionFactory sf = HibernateUtil.getSessionFactory();
		Session session = sf.openSession();
		Transaction tx = session.beginTransaction();

		Customer customer = session.get(Customer.class, id);
		System.out.println(customer);
		tx.commit();

	}

	@Override
	public void updateCustomer() {

		System.out.println("ENTER YOUR CHOICE FROM FOLLOWING:");
		System.out.println("1:UPDATE NAME");
		System.out.println("2:UPDATE EMAIL");
		System.out.println("3:UPDATE ADDRESS");
		System.out.println("4:UPDATE CONTACT NUMBER");
		System.out.println("5:EXIT");
		int choice = sc.nextInt();

		switch (choice) {
		case 1:
			updatename();
			break;
		case 2:
			updateEmailId();
			break;
		case 3:
			updateAddress();
			break;
		case 4:
			updateContactNumber();
			break;
		case 5:
			System.out.println("SUCCSESSFULLY EXIT...");

			break;
		default:
			break;
		}

	}

	public void updatename() {
		System.out.println("ENTER CUSTOMER ID WHO HAVE TO UPDATE NAME:");
		int id = sc.nextInt();
		System.out.println("ENTER NEW NAME:");
		String newname = sc.next();
		SessionFactory sf = HibernateUtil.getSessionFactory();
		Session session = sf.openSession();
		Transaction tx = session.beginTransaction();
		Customer customer = session.get(Customer.class, id);

		if (customer != null) {
			customer.setCustomerName(newname);
			session.saveOrUpdate(customer);
			tx.commit();
			System.out.println("NAME SUCCSESSFULLY UPDATED");
		} else {
			System.out.println("CUSTOMER ID NOT FOUND");
		}

	}

	public void updateEmailId() {
		System.out.println("ENTER CUSTOMER ID WHO WANT CHANGE EMAIL ID:");
		int id = sc.nextInt();
		System.out.println("ENTER THE NEW EMAIL ID:");
		String email = sc.next();
		SessionFactory sf = HibernateUtil.getSessionFactory();
		Session session = sf.openSession();
		Transaction tx = session.beginTransaction();
		Customer customer = session.get(Customer.class, id);

		if (customer != null) {
			customer.setEmailId(email);
			session.saveOrUpdate(customer);
			tx.commit();
			System.out.println("EMAIL SUCCSESSFULLY UPDATED");
		} else {
			System.out.println("CUSTOMER ID NOT FOUND");
		}

	}

	public void updateAddress() {
		System.out.println("ENTER CUSTOMER ID WHO WANT CHANGE ADDRESS :");
		int id = sc.nextInt();
		System.out.println("ENTER NEW ADDRESS:");
		String address = sc.next();
		SessionFactory sf = HibernateUtil.getSessionFactory();
		Session session = sf.openSession();
		Transaction tx = session.beginTransaction();
		Customer customer = session.get(Customer.class, id);

		if (customer != null) {
			customer.setCustomerAddress(address);
			session.saveOrUpdate(customer);
			tx.commit();
			System.out.println("ADDRESS SUCCSESSFULLY UPDATED");
		} else {
			System.out.println("CUSTOMER ID NOT FOUND");
		}

	}

	public void updateContactNumber() {
		System.out.println("ENTER CUSTOMER ID WHO WANT CHANGE ADDRESS :");
		int id = sc.nextInt();
		System.out.println("ENTER NEW CONTACT NUMBER:");
		long num = sc.nextLong();
		SessionFactory sf = HibernateUtil.getSessionFactory();
		Session session = sf.openSession();
		Transaction tx = session.beginTransaction();
		Customer customer = session.get(Customer.class, id);

		if (customer != null) {
			customer.setContactNumber(num);
			session.saveOrUpdate(customer);
			tx.commit();
			System.out.println("CONTACT NUMBER SUCCSESSFULLY UPDATED");
		} else {
			System.out.println("CUSTOMER ID NOT FOUND");
		}

	}

	@Override
	public void deleteCustomer() {
		System.out.println("ENTER CUSTOMER ID :");
		int id = sc.nextInt();
		SessionFactory sf = HibernateUtil.getSessionFactory();
		Session session = sf.openSession();
		Transaction tx = session.beginTransaction();
		Customer customer = session.get(Customer.class, id);
		if (customer != null) {
			session.delete(customer);
			tx.commit();
			System.out.println("CUSTOMER SUCCESSFULLY DELETED");
		} else {
			System.out.println("CUSTOMER ID NOT FOUND");
		}

	}

	@Override
	public void getAccountDetails() {
		System.out.println("ENTER ACCOUNT ID :");
		int id = sc.nextInt();
		SessionFactory sf = HibernateUtil.getSessionFactory();
		Session session = sf.openSession();
		Transaction tx = session.beginTransaction();
		BankAccount account = session.get(BankAccount.class, id);

		if (account != null) {
			System.out.println(account);
			tx.commit();
		} else {
			System.out.println("ACCOUNT ID NOT FOUND");
		}

	}

	@Override
	public void checkBalance() {
		System.out.println("ENTER ACCOUNT ID :");
		int id = sc.nextInt();
		SessionFactory sf = HibernateUtil.getSessionFactory();
		Session session = sf.openSession();
		double accountbalance = session.get(BankAccount.class, id).getAccountBalance();
		System.out.println("ACCOUNT BALANCE IS:" + accountbalance);

	}

	public void depositMoney() {

		System.out.println("ENTER ACCOUNT ID:");
		int id = sc.nextInt();

		SessionFactory sf = HibernateUtil.getSessionFactory();
		Session session = sf.openSession();
		Transaction tx = session.beginTransaction();

		BankAccount account = session.get(BankAccount.class, id);

		if (account != null) {

			BankTransactions bankTransactions = new BankTransactions();

			bankTransactions.setTransactionType("DEPOSITED");

			System.out.println("ENTER AMOUNT YOU WANT TO DEPOSITE:");
			double amount = sc.nextDouble();

			bankTransactions.setTranscationAmmount(amount);

			double accountbalance = account.getAccountBalance();
			double newacountbalance = accountbalance + amount;

			account.setAccountBalance(newacountbalance);

			bankTransactions.setAccountId(account);

			List<BankTransactions> list = account.getBankTransactions();
			list.add(bankTransactions);

			account.setBankTransactions(list);

			session.saveOrUpdate(account);

			tx.commit();

			System.out.println("AMOUNT DEPOSITED SUCCESSFULLY");
		} else {
			System.out.println("ACCOUNT NOT FOUND");
		}
	}

	@Override
	public void withdrawMoney() {
		System.out.println("ENTER ACCOUNT ID:");
		int id = sc.nextInt();

		SessionFactory sf = HibernateUtil.getSessionFactory();
		Session session = sf.openSession();
		Transaction tx = session.beginTransaction();

		BankAccount account = session.get(BankAccount.class, id);

		if (account != null) {
			BankTransactions bankTransactions = new BankTransactions();
			bankTransactions.setTransactionType("WITHDRAWAL");

			System.out.println("ENTER AMOUNT YOU WANT TO WITHDRAW:");
			double withdrawamount = sc.nextDouble();

			double balance = account.getAccountBalance();
			if (balance >= withdrawamount) {
				bankTransactions.setTranscationAmmount(withdrawamount);
				double newaccountbalance = balance - withdrawamount;
				account.setAccountBalance(newaccountbalance);
				bankTransactions.setAccountId(account);

				List<BankTransactions> list = account.getBankTransactions();
				list.add(bankTransactions);

				account.setBankTransactions(list);

				session.saveOrUpdate(account);

				tx.commit();

				System.out.println("AMOUNT WITHDRAW SUCCESSFULLY");

			} else {
				throw new RuntimeException("ACCOUNT BALANCE IS LESS THAN WITHDRAWL AMOUNT");
			}

		} else {
			throw new RuntimeException("ACCOUNT DOES NOT EXIST");
		}

	}

	@Override
	public void transferMoney() {
		System.out.println("ENTER THE ACCOUNT ID OF SENDER:");
		int send = sc.nextInt();

		System.out.println("ENTER THE ACCOUNT ID OF RECEIVER:");
		int receive = sc.nextInt();

		SessionFactory sf = HibernateUtil.getSessionFactory();
		Session session = sf.openSession();
		Transaction tx = session.beginTransaction();

		BankAccount sender = session.get(BankAccount.class, send);
		BankAccount receiver = session.get(BankAccount.class, receive);

		if (sender != null && receiver != null) {

			BankTransactions bankTransactionsSender = new BankTransactions();
			BankTransactions bankTransactionsReceiver = new BankTransactions();
			bankTransactionsSender.setTransactionType("DEBIT");
			bankTransactionsReceiver.setTransactionType("CREDIT");

			System.out.println("ENTER THE AMOUNT YOU WANT TO SEND:");
			double sendingamount = sc.nextDouble();
			double senderAccBal = sender.getAccountBalance();

			double receiverAccbalance = receiver.getAccountBalance();

			if (senderAccBal >= sendingamount) {
				bankTransactionsSender.setTranscationAmmount(sendingamount);
				double newaccbalancesender = senderAccBal - sendingamount;
				sender.setAccountBalance(newaccbalancesender);
				bankTransactionsSender.setAccountId(sender);

				bankTransactionsReceiver.setTranscationAmmount(sendingamount);
				double newaccbalancereciver = receiverAccbalance + sendingamount;
				receiver.setAccountBalance(newaccbalancereciver);
				bankTransactionsReceiver.setAccountId(receiver);

				List<BankTransactions> senderList = sender.getBankTransactions();
				senderList.add(bankTransactionsSender);

				List<BankTransactions> ReceiverList = receiver.getBankTransactions();
				ReceiverList.add(bankTransactionsReceiver);

				sender.setBankTransactions(senderList);
				receiver.setBankTransactions(ReceiverList);

				session.saveOrUpdate(sender);
				session.saveOrUpdate(receiver);
				
				System.out.println("TRANSACTION COMPLETED SUCCESSFULLY!!!!");

				tx.commit();
				

			}else {
				throw new RuntimeException("ACCOUNT BALANCE IS LESS!!!!");
				}
		}else {
			throw new RuntimeException("ACCOUNT DOES NOT EXITS!!!");
		}

	}

	@Override
	public void getTransactionByAcccount() {
		System.out.println("ENTER ACCOUNT ID:");
		int id = sc.nextInt();

		SessionFactory sf = HibernateUtil.getSessionFactory();
		Session session = sf.openSession();

		BankAccount account = session.get(BankAccount.class, id);
		List<BankTransactions> transactionList = account.getBankTransactions();
		if (transactionList != null) {
			for (BankTransactions bankTransactions : transactionList) {
				System.out.println(bankTransactions);
			}
		} else {
			System.out.println("TRANSACTIONS DOES NOT EXIST");
		}
	}

	@Override
	public void getTransactionByAmount() {
		System.out.println("ENTER THE TRANSACTION AMOUNT:");
		double tramount=sc.nextDouble();
		SessionFactory sf=HibernateUtil.getSessionFactory();
		Session session=sf.openSession();
		Transaction tx=session.beginTransaction();
		
		Query query=session.createQuery("from BankTransactions where transcationAmmount=:transactionamount ");
		query.setParameter("transactionamount", tramount);
		
		List<BankTransactions> list=query.getResultList();
		for (BankTransactions bankTransactions : list) {
			System.out.println(bankTransactions);
		}
		System.out.println("LIST FETCHED.......");
		tx.commit();
		
	}

}
