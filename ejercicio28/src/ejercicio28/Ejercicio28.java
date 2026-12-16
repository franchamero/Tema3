package ejercicio28;

import java.util.Scanner;

public class Ejercicio28 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		double a, b, c;
		double sol1, sol2;
		double disc;
		
		Scanner sc = new Scanner(System.in);

		System.out.print("Introduce a: ");
		a = sc.nextDouble();
		System.out.print("Introduce b: ");
		b = sc.nextDouble();
		System.out.print("Introduce c: ");
		c = sc.nextDouble();
		
		disc = Math.pow(b,2) - 4 * a * c;
		sol1 = (-b + Math.sqrt(disc)) / (2 * a);
		sol2 = (-b - Math.sqrt(disc)) / (2 * a);
		if(disc<0) {
			System.out.println("La ecuación no es correcta ya que el interiror de la raiz es negativa");
		}
		else {
			System.out.println("Solución 1: " + String.format("%.2f", sol1));
			System.out.println("Solución 2: " + String.format("%.2f", sol2));
		}
		
		
	}
}