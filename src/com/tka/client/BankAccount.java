package com.tka.client;

public class BankAccount {
	private  double balance;
	String AccholderName;
	protected String Bankbranch;
	public String AccNum;
	public static final String BANK_NAME = "Bank of Java";
	
	 void BankAccount(String AccName,String Accno,double bal,String Bankbranch ) {
		this.AccholderName=AccName;
		this.AccNum=Accno;
		this.balance=bal;
		
		
	}
	 public void deposite(double amount) {
		 if(amount>0)
			 balance += amount;
	 }
	 public void withdraw(double amount) {
		 if(amount>0&& amount<=balance)
			 balance -= amount;
	 }
	 protected void showBranch() {
	       // System.out.println("Branch: " + bankbranch);
	 }

}
