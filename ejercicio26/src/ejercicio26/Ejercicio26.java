package ejercicio26;

import java.util.Scanner;

public class Ejercicio26 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		double num1, num2, num3, media;

		Scanner sc = new Scanner(System.in);

		System.out.print("Dame la primera nota: ");
		num1 = sc.nextDouble();
		System.out.print("Dame la segunda nota: ");
		num2 = sc.nextDouble();
		System.out.print("Dame la tercera nota: ");
		num3 = sc.nextDouble();

		media = (num1 + num2 + num3) / 3;

		System.out.println("La media de las notas es " + media);

		if (media >= 5.0) {
			System.out.println("Estas aprobado");
		} else {
			System.out.println("Estas suspendido");
		}

	}

}
