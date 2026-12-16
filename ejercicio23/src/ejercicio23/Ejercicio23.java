package ejercicio23;

import java.util.Scanner;

public class Ejercicio23 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int edad;
		Scanner sc = new Scanner(System.in);

		System.out.print("Dime tu edad: ");
		edad = sc.nextInt();

		if (edad >= 18) {
			System.out.println("Eres mayor de edad");
		} else {
			System.out.println("Eres menos de edad");
		}

	}

}
