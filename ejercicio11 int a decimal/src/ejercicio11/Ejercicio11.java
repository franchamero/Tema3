package ejercicio11;

import java.util.Scanner;

public class Ejercicio11 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num1;
		double min,hora,dia;
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Dame una cantidad en segundos: ");
		num1=sc.nextInt();
		
		min=num1/60.0;
		hora=(num1/60.0)/60.0;
		dia=((num1/60.0)/60.0)/24.0;
		
		System.out.println("La cantidad en minutos es "+(min));
		System.out.println("La cantidad en horas es "+(hora));
		System.out.println("La cantidad en dias es "+(dia));

	}

}
