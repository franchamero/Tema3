package ejercicio19;

import java.util.Scanner;

public class Ejercicio19 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n1, n2, n3, n4, edad, nacimiento;
		String nombre, nif, apellido1, apellido2;
		char a, b, c;

		Scanner sc = new Scanner(System.in);

//		System.out.print("Dime tu nombre y apellidos: ");
//		nombre = sc.nextLine();
//		n1 = nombre.length();
//		System.out.println("Tiene una cadena de " + n1);
//
//		a = nombre.charAt(0);
//		b = nombre.charAt(n1 - 1);
//		System.out.println("La primera letra es " + a + ",  la ultima letra es la " + b);
//
//		System.out.println("Y la primera vez que aparece la letra a es en la posición " + nombre.indexOf('a'));
//
//		System.out.println("");
//
//		System.out.print("Dime tu NIF: ");
//		nif = sc.next();
//		n2 = nif.length();
//		c = nif.charAt(n2 - 1);
//
//		System.out.println("La última letra del tu NIF es la " + c);

		System.out.print("Dime tu nombre: ");
		nombre = sc.nextLine();
		n1 = nombre.length();

		System.out.print("Dime tu primer apellido: ");
		apellido1 = sc.nextLine();
		n3 = apellido1.length();

		System.out.print("Dime tu segundo apellido: ");
		apellido2 = sc.nextLine();
		n4 = apellido2.length();

		System.out.print("Dime en que año naciste:  ");
		nacimiento = sc.nextInt();
		edad = 2026 - nacimiento;

		System.out.println("" + nombre.charAt(0) + apellido1.charAt(0) + apellido2.charAt(0) + edad);
	}

}
