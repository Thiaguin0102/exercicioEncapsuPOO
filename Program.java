package application;

import java.util.Locale;
import java.util.Scanner;

import entities.Clientes;

public class Program {
	public static void main(String[] arg) {
		Scanner sc = new Scanner(System.in);
		Locale.setDefault(Locale.US);
		
		// Cadastro da Conta
		System.out.println("-------------Cadastro da Conta-------------");
		System.out.print("Digite o número da conta: ");
		String numAccount = sc.nextLine();
		System.out.print("Digite seu nome: ");
		String name = sc.nextLine();
		System.out.print("Deseja fazer um depósito inicial (s/n): ");
		String escolha = sc.nextLine();
		
		System.out.println();
		
		Clientes customer = new Clientes();
		
		// Com String não se usa "==", se usa "equalsIgnoreCase("s")"
		if (escolha.equalsIgnoreCase("s")) {
			System.out.println("Digite o valor que deseja depositar: ");
			double depositAmount = sc.nextDouble();
			customer = new Clientes(numAccount, name,  depositAmount);
		}else {
			customer = new Clientes(numAccount, name);
		}
		
		boolean run = true;
		while (run) {
			System.out.println("--------------------------------------------");
			System.out.println("Enter the desired option: ");
			System.out.println("1 - Whit");
			System.out.println("2 - Deposit");
			System.out.println("3 - Close");
			System.out.println("--------------------------------------------");
			int choice = sc.nextInt();
			switch(choice) {
				case 1:
					System.out.print("Enter the amount you want to withdrawal: ");
					double withdrawal  = sc.nextDouble();
					customer.whithdrawal(withdrawal);
					System.out.println("Saque efetuado com sucesso!");
					System.out.println("-------Data-----");
					System.out.println(customer);
					break;
				case 2:
					System.out.print("Enter the amount you want to deposit: ");
					double depositAmount2 = sc.nextDouble();
					customer.deposit(depositAmount2);
					System.out.println("Depósito efetuado com sucesso!");
					System.out.println(customer);;
					break;
				case 3:
					 System.out.println("Program terminated!");
					 run = false;
					 break;
				default:
					System.out.println("Invalid Option!");
			}
		}
	}
}
