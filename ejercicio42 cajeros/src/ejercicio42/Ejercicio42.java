package ejercicio42;

import java.util.Scanner;

public class Ejercicio42 {

	void imprimir_menu() {
		System.out.println("1) Consultar saldo");
		System.out.println("2) Introducir dinero");
		System.out.println("3) Extraer dinero");
		System.out.println("4) Salir");
		System.out.println("------------------------");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int opcion, dinero, extraer, saldo = 1000;
		Ejercicio42 op1 = new Ejercicio42();

		Scanner sc = new Scanner(System.in);

		do {
			op1.imprimir_menu();
			System.out.print("Introduce la opción: ");
			opcion = sc.nextInt();

			switch (opcion) {
			case 1:
				System.out.println("Tu saldo se de " + saldo + "€");
				break;
			case 2:
				System.out.print("Cuanto dinero quieres introducir: ");
				dinero = sc.nextInt();
				System.out.print("Has ingresado " + dinero + "€");
				System.out.println("Tu saldo se de " + (saldo + dinero) + "€");
				saldo+=dinero;
				break;
			case 3:
				System.out.print("Cuanto dinero quieres extraer: ");
				extraer = sc.nextInt();
				saldo = saldo - extraer;
				if (saldo <= 0) {
					System.out.println("No te queda dinero en la cuenta");
				} else {
					System.out.println("Tu saldo se de " + (saldo) + "€");
				}

				break;
			default:
				System.out.println("Opcion no valida");

			}
		} while (opcion != 4);
		System.out.println("HAS SALIDO DEL CAJERO");
	}
}
