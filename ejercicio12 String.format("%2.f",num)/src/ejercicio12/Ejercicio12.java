package ejercicio12;

import java.util.Scanner;

public class Ejercicio12 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num1;
		double num2;
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Dame una cantidad de likes: ");
		
		num1=sc.nextInt();
		num2=num1/1000.0;
		System.out.println("Tiene "+ String.format("%.1f", num2)+"K likes");

	}

}
