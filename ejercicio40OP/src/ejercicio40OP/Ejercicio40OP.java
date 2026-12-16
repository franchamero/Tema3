package ejercicio40OP;

import java.util.Random;
import java.util.Scanner;

public class Ejercicio40OP {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Random azar = new Random();
		Scanner sc = new Scanner(System.in);
		int numero_a_adivinar = azar.nextInt(50);
		int num1, i = 1,i2=1;

		while (i <= 3) {
			do {
				System.out.print("Adivina el numero: ");
				num1 = sc.nextInt();
				if (num1 > numero_a_adivinar) {
					System.out.println("" + num1 + " es menor al numero a adivinar");
				} else {
					System.out.println("" + num1 + " es mayor al numero a adivinar");
				}
				i++;
				i2++;

			} while (num1 != numero_a_adivinar);
			
			System.out.println("");
			System.out.println("HAS ADIVINADO EL NUMERO!!!");
			System.out.println("Has realizado " + (i2 - 1) + " intentos");
		}
		

	}

}
