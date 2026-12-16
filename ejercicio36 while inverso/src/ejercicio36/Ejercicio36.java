package ejercicio36;

import java.util.Scanner;

public class Ejercicio36 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String palabra;
		int i = 0, n;
		Scanner sc = new Scanner(System.in);

		System.out.print("Dime una palabra: ");
		palabra = sc.next();

		n = palabra.length();
//		A)
//		while (i < n) {
//			System.out.println("El caracter " + i + " es la " + palabra.charAt(i));
//			i++;
//		}
		
//		B)
		i = n - 1;
		while (i >= 0) {
			System.out.println("El caracter " + i + " es la " + palabra.charAt(i));
			i--;
		}

	}

}
