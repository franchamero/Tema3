package ejercicio50;

import java.util.Scanner;

public class Ejercicio50 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String correo , nif , telefono ;
		Scanner sc = new Scanner(System.in);

		System.out.print("Dime tu correo electronico: ");
		correo = sc.next();
		if (correo.matches ("\\w+@\\w+\\.{2,3}") ){
			System.out.print("Es correcto ");
		} else {
			System.out.println("Es incorrecto");
		}
		
		System.out.println("");
		
		System.out.print("Dime tu numero de telefono: ");
		telefono = sc.next();
		if (telefono.matches("[67]\\d{8}")) {
			System.out.print("Es correcto ");
		} else {
			System.out.println("Es incorrecto");
		}
		
		System.out.println("");
		
		System.out.print("Dime tu NIF: ");
		nif = sc.next();
		if (nif.matches("\\d{8}[a-zA-Z]")) {
			System.out.print("Es correcto ");
		} else {
			System.out.println("Es incorrecto");
		}

	}

}
