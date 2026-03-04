package entities;

public class Clientes {
	private String numAccount;
	private String name;
	private double balance;
	
	public Clientes() {
	}
	
	public Clientes(String numAccount, String name, double depositAmount) {
		this.numAccount = numAccount;
		this.name = name;
		this.balance = depositAmount;
	}

	public Clientes(String numAccount, String name) {
		this.numAccount = numAccount;
		this.name = name;
	}

	public String getNumAccount() {
		return numAccount;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getDepositAmount() {
		return balance;
	}

	public double deposit(double value) {
		return balance += value;
	}
	
	public double whithdrawal(double value) {
		if (value > balance) {
			System.out.print("Saldo Indiponível! Seu saldo é de: ");
			return balance;
		}else {
			return balance -= value + 5;
		}
	}
	
	public String toString() {
		return "Name: " + name + ", Account Number: " + numAccount + ", Balance: " + balance;
	}
}


