package com.tka.client;

public class Bank {
	private int balance=1000;
	void withdraw(int amount) {
		if (amount<=balance) {
			balance-=amount;
			System.out.println("Withdraw su");
			
		}else {
			System.out.println("IN balan");
		}
		System.out.println();
	}

}
