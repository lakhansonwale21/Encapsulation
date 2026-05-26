package com.person;

public class Account {
	
	private int acc = 1234;
	private String name = "Lakhan";
	private double balance = 10000.00;
	private int pin = 1224;
	
	public void payment(double amount, int pin) {
		 
	   if (pin == this.pin) {
		   if(amount <= balance ) {
			   balance = balance - amount;
			   System.out.println("Payment Done");
			   System.out.println("Available balance =" + balance);
		   }
		   else {
			   System.out.println("Insufficient balance");
		   }
	   }	
	   else {
		   System.out.println("Wrong pin");
	   }
	}	
	
	public void showbalance(int pin) {
		if(pin == this.pin) {
			System.out.println("Balance = " + this.balance);
		}
		else {
			System.out.println("Wrong pin");
		}
		
	}
	

}
