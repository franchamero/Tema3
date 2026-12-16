package ejercicio24;

import java.util.Scanner;

public class Ejercicio24 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num1;
		Scanner sc = new Scanner(System.in);

		System.out.print("Dame un numero entero: ");
		num1 = sc.nextInt();

		if (num1 % 2 == 0) {
			System.out.println("Es un numero par");

		} else {
			System.out.println("Es un numero impar");
		}

	}

}
