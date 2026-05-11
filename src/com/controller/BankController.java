package com.controller;

import java.util.Scanner;

import com.services.BankServices;
import com.servicesImple.BankServiceImple;

public class BankController {

	public static void main(String[] args) {

		System.out.println("====================================");
		System.out.println("| ONLINE BANKING TRANSACTION SYSTEM |");
		boolean flag = true;
		Scanner sc = new Scanner(System.in);
		BankServices bank = new BankServiceImple();
		while (flag) {

			System.out.println("=====================================");
			System.out.println("|             HOME PAGE              |");
			System.out.println("=====================================");
			System.out.println("|1.CREATE CUSTOMER/ACCOUNT           |");
			System.out.println("|2.SHOW CUSTOMER DETAILS             |");
			System.out.println("|3.UPDATE CUSTOMER DETAILS           |");
			System.out.println("|4.DELETE CUSTOMER                   |");
			System.out.println("|5.SHOW ACCOUNT DETAILS              |");
			System.out.println("|6.CHECK ACCOUNT BALANCE             |");
			System.out.println("|7.DEPOSITE MONEY                    |");
			System.out.println("|8.WITHDRAW MONEY                    |");
			System.out.println("|9.TRANSFER MONEY                    |");
			System.out.println("|10.SHOW TRANSACTION DETAILS         |");
			System.out.println("|11.SHOW TRANSACTION BY AMOUNT       |");
			System.out.println("|12.EXIT                             |");
			System.out.println("======================================");
			System.out.println("+====================================+");
			System.out.print("ENTER A CHOCE BETWEEN 1 TO 12:");
			int choice=sc.nextInt();

			switch (choice) {
			case 1:
				bank.createCustomerAccount();
				break;
			case 2:
				bank.getCustomerById();
				break;
			case 3:
				bank.updateCustomer();
				break;
			case 4:
				bank.deleteCustomer();
				break;
			case 5:
				bank.getAccountDetails();
				break;
			case 6:
				bank.checkBalance();
				break;
			case 7:
				bank.depositMoney();
				break;
			case 8:
				bank.withdrawMoney();
				break;
			case 9:
				bank.transferMoney();
				break;
			case 10:
				bank.getTransactionByAcccount();
				break;
			case 11:
				bank.getTransactionByAmount();
				break;
			case 12:
				flag=false;
				System.out.println("SUCSESSFULLY EXITED.....");
				break;
			default:
				System.out.println("YOU HAVE ENTERED WRONG CHOICE!!!!!");

			}

		}
		sc.close();
		System.out.println("+===================================+");
		System.out.println("|       THANKS FOR BANKING          |");
		System.out.println("+===================================+");

	}

}
