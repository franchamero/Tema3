package ejercicio38;

import java.util.Scanner;

public class Ejercicio38 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num1, num2 = 0, num3 = 0;
		;
		Scanner sc = new Scanner(System.in);

		do {
			System.out.print("Dime un numero entero:");
			num1 = sc.nextInt();
			if (num1 % 2 == 0) {
				num2 = num2 + num1;
			} else {
				num3 = num3 + num1;
			}

		} while (num1 != 0);
		System.out.println("Los numero pares suman: " + num2);
		System.out.println("Los numero impares suman: " + num3);

	}

}
