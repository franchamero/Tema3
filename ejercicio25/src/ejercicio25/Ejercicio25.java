package ejercicio25;

import java.util.Scanner;

public class Ejercicio25 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int año;

		Scanner sc = new Scanner(System.in);

		System.out.print("Dime un año: ");
		año = sc.nextInt();

		if ((año % 4 == 0) && ((año % 100 != 0) || (año % 400 == 0))) {
			System.out.println("El año " + año + " es un año bisiesto");
		} else {
			System.out.println("El año " + año + " no es un año bisiesto");
		}

	}

}
