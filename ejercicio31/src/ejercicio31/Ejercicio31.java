package ejercicio31;

import java.util.Scanner;

public class Ejercicio31 {

	public static void main(String[] args) {

		int num1;
		Scanner sc = new Scanner(System.in);

		System.out.print("Dime un numero: ");
		num1 = sc.nextInt();

		if ((num1 >= 0 && num1 <= 10)) {
			switch (num1) {
			case 0, 1, 2:
				System.out.println("Muy deficiente");
				break;
			case 3, 4:
				System.out.println("Insuficiente");
				break;
			case 5:
				System.out.println("Suficiente");
				break;
			case 6:
				System.out.println("Bien");
				break;
			case 7, 8:
				System.out.println("Notable");
				break;
			case 9:
				System.out.println("Sobresaliente");
				break;
			case 10:
				System.out.println("Matrícula de honor");
				break;

			}
		} else {
			System.out.println("Escribe un numero entre 0 y 10");
		}

	}

}
