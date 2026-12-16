package ejercicio50B;

import java.util.Scanner;

public class Ejercicio50B {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String iban,fecha,dominio;
		Scanner sc = new Scanner(System.in);

		System.out.print("Dime tu cuenta bancaria en formato IBAN: ");
		iban = sc.next();
		if (iban.matches("ES\\d{2}-\\d{4}-\\d{4}-\\d{2}-\\d{10}")) {// ES\\d{22}
			System.out.println("Es correcto");
		}else {
			System.out.println("Es incorrecto");
		}
		
		System.out.print("Fecha de tu formato: ");
		fecha = sc.next();
		if (fecha.matches("[0-9]|1[0-2]|20\\d{2}")) { 
			System.out.println("Es correcto");
		}else {
			System.out.println("Es incorrecto");
		}
		
		System.out.print("Dime tu dominio: ");
		dominio = sc.next();
		if (dominio.matches("[0-9]|1[0-2]|20\\d{2}")) { 
			System.out.println("Es correcto");
		}else {
			System.out.println("Es incorrecto");
		}
	}

}
