package ejercicio34;

import java.util.Scanner;

public class Ejercicio34 {

	static void imprimir_menu() {
		System.out.println("---TIPOS DE HABITACIONES DISPONIBLES---");
		System.out.println("1) Simple 80€/noche");
		System.out.println("2) Doble 150€/noche");
		System.out.println("3) Triple 450€/noche");
		System.out.println("------------------------");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		final int SIMPLE = 80;
		final int DOBLE = 150;
		final int TRIPLE = 200;
		int opcion, persona, noche, precio;
		//Ejercicio34 op1 = new Ejercicio34();
		Scanner sc = new Scanner(System.in);

		Ejercicio34.imprimir_menu();
		System.out.print("Que tipo de habitación quieres: ");
		opcion = sc.nextInt();
		System.out.print("Cuantas personas sois: ");
		persona = sc.nextInt();
		System.out.print("Cuantas noches te alojas: ");
		noche = sc.nextInt();

		switch (opcion) {
		case 1:
			if (persona != 1) {
				precio = SIMPLE * noche;
				System.out.println("Una habitacion simple para 1 persona y " + noche + " noches seria un total de "
						+ precio + "€");
			} else {
				System.out.println("Es una habitacion para 1 persona");
			}
			break;
		case 2:
			if (persona == 2) {
				precio = DOBLE * noche;
				System.out.println("Una habitacion doble para 2 personas y " + noche + " noches seria un total de "
						+ precio + "€");
			} else {
				System.out.println("Es una habitacion para 2 persona");
			}
			break;
		case 3:
			if (persona == 3) {
				precio = TRIPLE * noche;
				System.out.println("Una habitacion triple para 3 personas y " + noche + " noches seria un total de "
						+ precio + "€");
			} else {
				System.out.println("Es una habitacion para 3 persona");
			}
			break;

		}

	}

}
