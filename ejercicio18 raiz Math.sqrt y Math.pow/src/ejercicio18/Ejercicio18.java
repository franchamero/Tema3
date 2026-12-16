package ejercicio18;

import java.util.Scanner;

public class Ejercicio18 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		double a, b, c;
		double sol1, sol2;
		double disc;
		
		Scanner s = new Scanner(System.in);

		System.out.print("Introduce a: ");
		a = s.nextDouble();
		System.out.print("Introduce b: ");
		b = s.nextDouble();
		System.out.print("Introduce c: ");
		c = s.nextDouble();
		
		disc = Math.pow(b, 2) - 4 * a * c;//Math.pow(b,2) para poner potencias
		sol1 = (-b + Math.sqrt(disc)) / (2 * a);
		sol2 = (-b - Math.sqrt(disc)) / (2 * a);
		
		System.out.println("Solución 1: " + String.format("%.2f", sol1));
		System.out.println("Solución 2: " + String.format("%.2f", sol2));
	}
}
