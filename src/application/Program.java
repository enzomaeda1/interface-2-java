package application;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Scanner;

import entities.Contract;
import entities.Installments;
import services.ContractService;
import services.PaypalService;

public class Program {

	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		
		Scanner sc = new Scanner(System.in);
		
		DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		
		System.out.println("Entre os dados do contrato: ");
		System.out.print("Numero do contrato: ");
		
		int number = sc.nextInt();
		
		System.out.println("Data (dd/MM/yyyy): ");
		
		LocalDate date = LocalDate.parse(sc.next(), fmt);
		
		System.out.print("Valor do Contrato: ");
		
		double totalValue = sc.nextDouble();
		
		Contract obj = new Contract(number, date, totalValue);
		
		System.out.print("Entre com numero de parcelas: ");
		
		int n = sc.nextInt();
		
		ContractService contractService = new ContractService(new PaypalService());
		
		contractService.processContract(obj, n);
		
		for(Installments installments : obj.getInstallments()) {
			System.out.println(installments);
		}
		
		
		sc.close();
	}

}
